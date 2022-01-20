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

}
