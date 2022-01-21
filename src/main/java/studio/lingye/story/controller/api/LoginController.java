package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.annotation.SkipToken;
import studio.lingye.story.constant.UniSmsConstant;
import studio.lingye.story.manager.SmsManager;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

@RestController
@RequestMapping("api")
public class LoginController {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Autowired
    private SmsManager smsManager;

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
    public ResponseResult<Void> login(String mobile, String code) {
        boolean b = smsManager.checkVerifySms(UniSmsConstant.LOGIN_TEMPLATE_ID, mobile, code);
        if (!b) {
            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
        }
        // TODO 用户注册或登录
        return ResponseResult.success();
    }

    /**
     * 用户名密码登录
     * @param mobile
     * @param password
     * @return
     */
    @PostMapping("loginByPwd")
    public ResponseResult<Void> loginByPwd(String mobile, String password) {
        stringRedisTemplate.opsForValue().set("mobile", mobile);
        return ResponseResult.success();
    }

    /**
     * 发送忘记密码短信验证码
     * @param mobile
     * @return
     */
    @PostMapping("forget/sms")
    public ResponseResult<Void> forgetSms(String mobile) {
        smsManager.sendVerifySms(UniSmsConstant.FORGET_TEMPLATE_ID, mobile);
        return ResponseResult.success();
    }

    /**
     * 忘记密码
     * @param mobile
     * @param code
     * @param password
     * @return
     */
    @PostMapping("forget")
    public ResponseResult<Void> forget(String mobile, String code, String password) {
        boolean b = smsManager.checkVerifySms(UniSmsConstant.FORGET_TEMPLATE_ID, mobile, code);
        if (!b) {
            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
        }
        return ResponseResult.success();
    }

}
