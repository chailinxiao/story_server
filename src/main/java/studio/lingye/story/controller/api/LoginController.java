package studio.lingye.story.controller.api;

import org.apache.commons.codec.digest.DigestUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.annotation.SkipToken;
import studio.lingye.story.constant.UniSmsConstant;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.manager.SmsManager;
import studio.lingye.story.manager.TokenManager;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.LoginRegisterRequest;
import studio.lingye.story.model.response.LoginResponse;
import studio.lingye.story.service.IUserService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

@RestController
@RequestMapping("api")
public class LoginController {

    @Autowired
    private SmsManager smsManager;

    @Autowired
    private TokenManager tokenManager;

    @Autowired
    private IUserService userService;

    @Autowired
    private UserConverter userConverter;

//    /**
//     * 发送登录短信验证码
//     * @param mobile
//     * @return
//     */
//    @PostMapping("/register/sms")
//    @SkipToken
//    public ResponseResult<Void> registerSms(String mobile) {
//        User one = userService.getUniqueUser(mobile);
//        if (one != null) {
//            return ResponseResult.error(MessageCode.SERVICE_USER_EXIST);
//        }
//        smsManager.sendVerifySms(UniSmsConstant.REGISTER_TEMPLATE_ID, mobile);
//        return ResponseResult.success();
//    }
//
//    /**
//     * 短信验证码登录
//     * @param mobile
//     * @param code
//     * @return
//     */
//    @PostMapping("register")
//    @SkipToken
//    public ResponseResult<LoginResponse> register(String mobile, String code) {
//        boolean b = smsManager.checkVerifySms(UniSmsConstant.REGISTER_TEMPLATE_ID, mobile, code);
//        if (!b) {
//            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
//        }
//        User one = userService.getUniqueUser(mobile);
//        if (one != null) {
//            return ResponseResult.error(MessageCode.SERVICE_USER_EXIST);
//        }
//
//        one = new User();
//        one.setUserMobile(mobile);
//        userService.register(one);
//
//        String generate = tokenManager.generate(one.getUserId());
//        LoginResponse response = new LoginResponse();
//        response.setToken(generate);
//        response.setUserId(one.getUserId());
//        response.setUser(userConverter.userPo2Response(one));
//        return ResponseResult.success(response);
//    }

    /**
     * 注册
     * @param request
     * @return
     */
    @PostMapping("/register")
    @SkipToken
    public ResponseResult<Void> register(LoginRegisterRequest request) {
        User user = new User();
        user.setLoginName(request.getLoginName());
        user.setUserPassword(DigestUtils.md5Hex(request.getPassword()));
        userService.register(user);
        return ResponseResult.success();
    }

    /**
     * 发送登录短信验证码
     * @param mobile
     * @return
     */
    @PostMapping("/login/sms")
    @SkipToken
    public ResponseResult<Void> loginSms(String mobile) {
        smsManager.sendVerifySms(UniSmsConstant.LOGIN_TEMPLATE_ID, mobile);
        return ResponseResult.success();
    }

    /**
     * 短信验证码登录
     * @param mobile
     * @param code
     * @return
     */
    @PostMapping("login")
    @SkipToken
    public ResponseResult<LoginResponse> login(String mobile, String code) {
        boolean b = smsManager.checkVerifySms(UniSmsConstant.LOGIN_TEMPLATE_ID, mobile, code);
        if (!b) {
            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
        }
        User one = userService.getUniqueUser(mobile);
        if (one == null) {
            one = new User();
            one.setLoginName(mobile);
            one.setUserMobile(mobile);
            userService.register(one);
        }
        String generate = tokenManager.generate(one.getUserId());
        LoginResponse response = new LoginResponse();
        response.setToken(generate);
        response.setUserId(one.getUserId());
        response.setUser(userConverter.userPo2Response(one));
        return ResponseResult.success(response);
    }

    /**
     * 用户名密码登录
     * @param mobile
     * @param password
     * @return
     */
    @PostMapping("loginByPwd")
    @SkipToken
    public ResponseResult<LoginResponse> loginByPwd(String loginName, String password) {
        User one = userService.getUniqueUser(loginName);
        if (one == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        if (!DigestUtils.md5Hex(password).equals(one.getUserPassword())) {
            return ResponseResult.error(MessageCode.SERVICE_USER_PASSWORD_ERROR);
        }
        String generate = tokenManager.generate(one.getUserId());
        LoginResponse response = new LoginResponse();
        response.setToken(generate);
        response.setUserId(one.getUserId());
        response.setUser(userConverter.userPo2Response(one));
        return ResponseResult.success(response);
    }

//    /**
//     * 发送忘记密码短信验证码
//     * @param mobile
//     * @return
//     */
//    @PostMapping("forget/sms")
//    @SkipToken
//    public ResponseResult<Void> forgetSms(String mobile) {
//        User one = userService.getUniqueUser(mobile);
//        if (one == null) {
//            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
//        }
//        smsManager.sendVerifySms(UniSmsConstant.FORGET_TEMPLATE_ID, mobile);
//        return ResponseResult.success();
//    }
//
//    /**
//     * 忘记密码
//     * @param mobile
//     * @param code
//     * @return
//     */
//    @PostMapping("forget/check")
//    @SkipToken
//    public ResponseResult<Void> forgetCheck(String mobile, String code) {
//        User one = userService.getUniqueUser(mobile);
//        if (one == null) {
//            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
//        }
//        boolean b = smsManager.checkVerifySms(UniSmsConstant.FORGET_TEMPLATE_ID, mobile, code);
//        if (!b) {
//            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
//        }
//        return ResponseResult.success();
//    }
//
//    /**
//     * 忘记密码
//     * @param mobile
//     * @param password
//     * @return
//     */
//    @PostMapping("forget")
//    @SkipToken
//    public ResponseResult<Void> forget(String mobile, String password) {
//        User one = userService.getUniqueUser(mobile);
//        if (one == null) {
//            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
//        }
//        userService.lambdaUpdate()
//                .set(User::getUserPassword, DigestUtils.md5Hex(password))
//                .eq(User::getUserId, one.getUserId())
//                .update();
//        return ResponseResult.success();
//    }

}
