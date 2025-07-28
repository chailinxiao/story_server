package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.annotation.SkipToken;
import studio.lingye.story.model.request.LoginRequest;
import studio.lingye.story.model.response.LoginResponse;
import studio.lingye.story.service.ILoginService;
import studio.lingye.story.util.ResponseResult;

@RestController
@RequestMapping("api")
public class LoginController {

    @Autowired
    private ILoginService loginService;

    /**
     * 用户名密码登录
     * @param request
     * @return
     */
    @PostMapping("login")
    @SkipToken
    public ResponseResult<LoginResponse.Response> login(LoginRequest.UserRequest request) {
        return loginService.login(request);
    }

    /**
     * 发送邮箱注册验证码
     * @param request
     * @return
     */
    @PostMapping("/register/mail/sendCode")
    @SkipToken
    public ResponseResult<Void> mailRegisterSendCode(LoginRequest.MailRequest request) {
        return loginService.mailRegisterSendCode(request);
    }

    /**
     * 注册
     * @param request
     * @return
     */
    @PostMapping("/register/mail")
    @SkipToken
    public ResponseResult<Void> mailRegister(LoginRequest.MailRequest request) {
        return loginService.mailRegister(request);
    }

    /**
     * 邮箱登录
     * @param request
     * @return
     */
    @PostMapping("login/mail")
    @SkipToken
    public ResponseResult<LoginResponse.Response> mailLogin(LoginRequest.MailRequest request) {
        return loginService.mailLogin(request);
    }

    /**
     * 发送忘记密码短信验证码
     * @param request
     * @return
     */
    @PostMapping("forget/mail/sendCode")
    @SkipToken
    public ResponseResult<Void> mailForgetSendCode(LoginRequest.MailRequest request) {
        return loginService.mailForgetSendCode(request);
    }

    /**
     * 忘记密码
     * @param request
     * @return
     */
    @PostMapping("forget/mail")
    @SkipToken
    public ResponseResult<Void> mailForget(LoginRequest.MailRequest request) {
        return loginService.mailForget(request);
    }


    /**
     * 发送邮箱注册验证码
     * @param request
     * @return
     */
    @PostMapping("/register/sms/sendCode")
    @SkipToken
    public ResponseResult<Void> smsRegisterSendCode(LoginRequest.SmsRequest request) {
        return loginService.smsRegisterSendCode(request);
    }

    /**
     * 注册
     * @param request
     * @return
     */
    @PostMapping("/register/sms")
    @SkipToken
    public ResponseResult<Void> smsRegister(LoginRequest.SmsRequest request) {
        return loginService.smsRegister(request);
    }

    /**
     * 邮箱登录
     * @param request
     * @return
     */
    @PostMapping("login/sms")
    @SkipToken
    public ResponseResult<LoginResponse.Response> smsLogin(LoginRequest.SmsRequest request) {
        return loginService.smsLogin(request);
    }

    /**
     * 发送忘记密码短信验证码
     * @param request
     * @return
     */
    @PostMapping("forget/sms/sendCode")
    @SkipToken
    public ResponseResult<Void> smsForgetSendCode(LoginRequest.SmsRequest request) {
        return loginService.smsForgetSendCode(request);
    }

    /**
     * 忘记密码
     * @param request
     * @return
     */
    @PostMapping("forget/sms")
    @SkipToken
    public ResponseResult<Void> smsForget(LoginRequest.SmsRequest request) {
        return loginService.smsForget(request);
    }

}
