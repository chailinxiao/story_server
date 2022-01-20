package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.util.Response;

@RestController
@RequestMapping("api")
public class LoginController {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    /**
     * 发送登录短信验证码
     * @param mobile
     * @return
     */
    @PostMapping("login/sms")
    public Response<Void> loginSms(String mobile) {
        return Response.success();
    }

    /**
     * 短信验证码登录
     * @param mobile
     * @param code
     * @return
     */
    @PostMapping("login")
    public Response<Void> login(String mobile, String code) {
        return Response.success();
    }

    /**
     * 用户名密码登录
     * @param mobile
     * @param password
     * @return
     */
    @PostMapping("loginByPwd")
    public Response<Void> loginByPwd(String mobile, String password) {
        stringRedisTemplate.opsForValue().set("mobile", mobile);
        return Response.success();
    }

    /**
     * 发送忘记密码短信验证码
     * @param mobile
     * @return
     */
    @PostMapping("forget/sms")
    public Response<Void> forgetSms(String mobile) {
        return Response.success();
    }

    /**
     * 忘记密码
     * @param mobile
     * @param code
     * @param password
     * @return
     */
    @PostMapping("forget")
    public Response<Void> forget(String mobile, String code, String password) {
        return Response.success();
    }

}
