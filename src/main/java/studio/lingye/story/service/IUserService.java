package studio.lingye.story.service;

import studio.lingye.story.model.po.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 用户信息表 服务类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-01-17
 */
public interface IUserService extends IService<User> {

    User getUniqueUser(String loginName);

    /**
     * 注册用户
     * @param user
     */
    void register(User user);

    /**
     * 注销用户
     * @param user
     */
    void revoke(User user);

}
