package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import studio.lingye.story.client.sms.UniSmsClient;
import studio.lingye.story.constant.SystemConstant;
import studio.lingye.story.constant.cache.SmsCacheConstant;
import studio.lingye.story.constant.cache.TokenCacheConstant;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.LoginRequest;
import studio.lingye.story.model.response.LoginResponse;
import studio.lingye.story.service.ILoginService;
import studio.lingye.story.service.IUserService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class LoginServiceImpl implements ILoginService {

    @Autowired
    private IUserService userService;

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String mailFrom;

    @Autowired
    private UniSmsClient uniSmsClient;

    @Autowired
    private UserConverter userConverter;

    private static final String MAIL_REGISTER_TEMPLATE_ID = "mailRegister";

    private static final String MAIL_FORGET_TEMPLATE_ID = "mailForget";

    private static final String SMS_REGISTER_TEMPLATE_ID = "pub_verif_register";

    private static final String SMS_FORGET_TEMPLATE_ID = "pub_verif_resetpass";

    private static final String CACHE_KEY = "story:code:%s:%s";

    public static final Integer CODE_EXPIRED = 15 * 60;

    @Override
    public ResponseResult<LoginResponse.Response> login(LoginRequest.UserRequest request) {
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getLoginName, request.getLoginName());
        User user = userService.getOne(userQueryWrapper);
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        if (!DigestUtils.md5Hex(request.getPassword()).equals(user.getUserPassword())) {
            return ResponseResult.error(MessageCode.SERVICE_USER_PASSWORD_ERROR);
        }
        String token = generateToken(user.getUserId());
        LoginResponse.Response response = new LoginResponse.Response();
        response.setToken(token);
        response.setUserId(user.getUserId());
        response.setUser(userConverter.entity2DetailResponse(user));
        return ResponseResult.success(response);
    }

    @Override
    public ResponseResult<Void> mailRegisterSendCode(LoginRequest.MailRequest request) {
        String templateId = MAIL_REGISTER_TEMPLATE_ID;
        String mail = request.getMail();
        // 检查是否已经注册了
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMail, mail);
        int count = userService.count(userQueryWrapper);
        if (count > 0) {
            return ResponseResult.error(MessageCode.SERVICE_USER_EXIST);
        }
        // 检查发送的频率
        checkFrequency(templateId, mail);
        // 生成验证码
        String code = RandomStringUtils.randomNumeric(6);
        String codeKey = String.format(CACHE_KEY, templateId, mail);
        stringRedisTemplate.opsForValue().set(codeKey, code, CODE_EXPIRED, TimeUnit.SECONDS);
        // 发送邮件
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(mailFrom);
        message.setTo(request.getMail());
        message.setSubject("【" + SystemConstant.APP_NAME + "】邮箱验证码");
        message.setText("您的验证码是: " + code + "\n验证码5分钟内有效，请勿泄露！");
        javaMailSender.send(message);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> mailRegister(LoginRequest.MailRequest request) {
        String mail = request.getMail();
        // 校验验证码
        boolean checkCode = checkCode(MAIL_REGISTER_TEMPLATE_ID, mail, request.getCode());
        if (!checkCode) {
            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
        }
        // 检查是否已经注册了
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMail, mail);
        int count = userService.count(userQueryWrapper);
        if (count > 0) {
            return ResponseResult.error(MessageCode.SERVICE_USER_EXIST);
        }
        // 注册
        User mailUser = new User();
        mailUser.setLoginName(mail);
        mailUser.setUserMail(mail);
        mailUser.setUserPassword(DigestUtils.md5Hex(request.getPassword()));
        userService.register(mailUser);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<LoginResponse.Response> mailLogin(LoginRequest.MailRequest request) {
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMail, request.getMail());
        User user = userService.getOne(userQueryWrapper);
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        if (!DigestUtils.md5Hex(request.getPassword()).equals(user.getUserPassword())) {
            return ResponseResult.error(MessageCode.SERVICE_USER_PASSWORD_ERROR);
        }
        String token = generateToken(user.getUserId());
        LoginResponse.Response response = new LoginResponse.Response();
        response.setToken(token);
        response.setUserId(user.getUserId());
        response.setUser(userConverter.entity2DetailResponse(user));
        return ResponseResult.success(response);
    }

    @Override
    public ResponseResult<Void> mailForgetSendCode(LoginRequest.MailRequest request) {
        String templateId = MAIL_FORGET_TEMPLATE_ID;
        String mail = request.getMail();
        // 检查用户
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMail, mail);
        User user = userService.getOne(userQueryWrapper);
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        checkFrequency(templateId, mail);
        String code = RandomStringUtils.randomNumeric(6);
        String codeKey = String.format(CACHE_KEY, templateId, mail);
        stringRedisTemplate.opsForValue().set(codeKey, code, SmsCacheConstant.CODE_EXPIRED, TimeUnit.SECONDS);
        // 发送邮件
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(mailFrom);
        message.setTo(mail);
        message.setSubject("【" + SystemConstant.APP_NAME + "】邮箱验证码");
        message.setText("您的验证码是: " + code + "\n验证码5分钟内有效，请勿泄露！");
        javaMailSender.send(message);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> mailForget(LoginRequest.MailRequest request) {
        // 校验验证码
        boolean checkCode = checkCode(MAIL_FORGET_TEMPLATE_ID, request.getMail(), request.getCode());
        if (!checkCode) {
            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
        }
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMail, request.getMail());
        User user = userService.getOne(userQueryWrapper);
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        // 更新密码
        UpdateWrapper<User> userUpdateWrapper = new UpdateWrapper<>();
        userUpdateWrapper.lambda().set(User::getUserPassword, DigestUtils.md5Hex(request.getPassword()));
        userUpdateWrapper.lambda().eq(User::getUserId, user.getUserId());
        userService.update(userUpdateWrapper);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> smsRegisterSendCode(LoginRequest.SmsRequest request) {
        String templateId = SMS_REGISTER_TEMPLATE_ID;
        String mobile = request.getMobile();
        // 检查是否已经注册了
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMobile, mobile);
        int count = userService.count(userQueryWrapper);
        if (count > 0) {
            return ResponseResult.error(MessageCode.SERVICE_USER_EXIST);
        }
        // 检查发送的频率
        checkFrequency(templateId, mobile);
        // 生成验证码
        String code = RandomStringUtils.randomNumeric(6);
        String codeKey = String.format(CACHE_KEY, templateId, mobile);
        stringRedisTemplate.opsForValue().set(codeKey, code, CODE_EXPIRED, TimeUnit.SECONDS);
        // 发送短信
        Map<String, String> templateData = new HashMap<>();
        templateData.put("code", code);
        uniSmsClient.templateSend(mobile, templateId, templateData);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> smsRegister(LoginRequest.SmsRequest request) {
        String mobile = request.getMobile();
        // 校验验证码
        boolean checkCode = checkCode(SMS_REGISTER_TEMPLATE_ID, mobile, request.getCode());
        if (!checkCode) {
            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
        }
        // 检查是否已经注册了
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMobile, mobile);
        int count = userService.count(userQueryWrapper);
        if (count > 0) {
            return ResponseResult.error(MessageCode.SERVICE_USER_EXIST);
        }
        // 注册
        User mailUser = new User();
        mailUser.setLoginName(mobile);
        mailUser.setUserMail(mobile);
        mailUser.setUserPassword(DigestUtils.md5Hex(request.getPassword()));
        userService.register(mailUser);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<LoginResponse.Response> smsLogin(LoginRequest.SmsRequest request) {
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMobile, request.getMobile());
        User user = userService.getOne(userQueryWrapper);
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        if (!DigestUtils.md5Hex(request.getPassword()).equals(user.getUserPassword())) {
            return ResponseResult.error(MessageCode.SERVICE_USER_PASSWORD_ERROR);
        }
        String token = generateToken(user.getUserId());
        LoginResponse.Response response = new LoginResponse.Response();
        response.setToken(token);
        response.setUserId(user.getUserId());
        response.setUser(userConverter.entity2DetailResponse(user));
        return ResponseResult.success(response);
    }

    @Override
    public ResponseResult<Void> smsForgetSendCode(LoginRequest.SmsRequest request) {
        String templateId = SMS_FORGET_TEMPLATE_ID;
        String mobile = request.getMobile();
        // 检查用户
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMobile, mobile);
        User user = userService.getOne(userQueryWrapper);
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        checkFrequency(templateId, mobile);
        String code = RandomStringUtils.randomNumeric(6);
        String codeKey = String.format(CACHE_KEY, templateId, mobile);
        stringRedisTemplate.opsForValue().set(codeKey, code, SmsCacheConstant.CODE_EXPIRED, TimeUnit.SECONDS);
        // 发送短信
        Map<String, String> templateData = new HashMap<>();
        templateData.put("code", code);
        uniSmsClient.templateSend(mobile, templateId, templateData);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> smsForget(LoginRequest.SmsRequest request) {
        String mobile = request.getMobile();
        // 校验验证码
        boolean checkCode = checkCode(MAIL_FORGET_TEMPLATE_ID, mobile, request.getCode());
        if (!checkCode) {
            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
        }
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMobile, mobile);
        User user = userService.getOne(userQueryWrapper);
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        // 更新密码
        UpdateWrapper<User> userUpdateWrapper = new UpdateWrapper<>();
        userUpdateWrapper.lambda().set(User::getUserPassword, DigestUtils.md5Hex(request.getPassword()));
        userUpdateWrapper.lambda().eq(User::getUserId, user.getUserId());
        userService.update(userUpdateWrapper);
        return ResponseResult.success();
    }


    private String generateToken(Long userId) {
        String token = UUID.randomUUID().toString();
        String tokenKey = TokenCacheConstant.getTokenKey(token);
        stringRedisTemplate.opsForValue().set(tokenKey, String.valueOf(userId), TokenCacheConstant.TOKEN_EXPIRED, TimeUnit.SECONDS);
        return token;
    }

    private boolean checkToken(String token, String userId) {
        String tokenKey = TokenCacheConstant.getTokenKey(token);
        String tokenRemote = stringRedisTemplate.opsForValue().get(tokenKey);
        if (StringUtils.isNotBlank(tokenRemote) && tokenRemote.equals(userId)) {
            return true;
        }
        return false;
    }

    private boolean checkCode(String templateId, String mobile, String code) {
        String codeKey = String.format(CACHE_KEY, templateId, mobile);
        String s = stringRedisTemplate.opsForValue().get(codeKey);
        return StringUtils.isNotBlank(s) && s.equals(code);
    }

    private void checkFrequency(String templateId, String mobile) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        String format = sdf.format(new Date());
        String codeFrequencyKey = SmsCacheConstant.getCodeFrequencyKey(templateId, mobile, format);
        Long increment = stringRedisTemplate.opsForValue().increment(codeFrequencyKey);
        if (increment >= SmsCacheConstant.CODE_FREQUENCY_LIMIT) {
            throw new CodeMessageException(MessageCode.THIRD_SMS_FREQUENCY);
        }
    }

}
