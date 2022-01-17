package studio.lingye.story.service.impl;

import studio.lingye.story.model.po.User;
import studio.lingye.story.mapper.UserMapper;
import studio.lingye.story.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户信息表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-01-17
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

}
