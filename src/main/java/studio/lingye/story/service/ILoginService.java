package studio.lingye.story.service;

import studio.lingye.story.model.request.LoginRequest;
import studio.lingye.story.model.response.LoginResponse;
import studio.lingye.story.util.ResponseResult;

public interface ILoginService {

    /**
     * 邮箱登录
     * @param request
     * @return
     */
    ResponseResult<LoginResponse.Response> login(LoginRequest.UserRequest request);

    /**
     * 发送邮箱注册验证码
     * @param request
     * @return
     */
    ResponseResult<Void> mailRegisterSendCode(LoginRequest.MailRequest request);

    /**
     * 邮箱注册
     * @param request
     * @return
     */
    ResponseResult<Void> mailRegister(LoginRequest.MailRequest request);

    /**
     * 邮箱登录
     * @param request
     * @return
     */
    ResponseResult<LoginResponse.Response> mailLogin(LoginRequest.MailRequest request);

    /**
     * 忘记密码
     * @param request
     * @return
     */
    ResponseResult<Void> mailForgetSendCode(LoginRequest.MailRequest request);

    /**
     * 忘记密码
     * @param request
     * @return
     */
    ResponseResult<Void> mailForget(LoginRequest.MailRequest request);

    // -----------------------------------------------------------------------------------------------------------------
    /**
     * 发送邮箱注册验证码
     * @param request
     * @return
     */
    ResponseResult<Void> smsRegisterSendCode(LoginRequest.SmsRequest request);

    /**
     * 邮箱注册
     * @param request
     * @return
     */
    ResponseResult<Void> smsRegister(LoginRequest.SmsRequest request);

    /**
     * 邮箱登录
     * @param request
     * @return
     */
    ResponseResult<LoginResponse.Response> smsLogin(LoginRequest.SmsRequest request);

    /**
     * 忘记密码
     * @param request
     * @return
     */
    ResponseResult<Void> smsForgetSendCode(LoginRequest.SmsRequest request);

    /**
     * 忘记密码
     * @param request
     * @return
     */
    ResponseResult<Void> smsForget(LoginRequest.SmsRequest request);

}
