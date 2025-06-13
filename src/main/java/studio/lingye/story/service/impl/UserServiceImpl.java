package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import studio.lingye.story.client.avatar.MultiAvatarClient;
import studio.lingye.story.constant.SystemConstant;
import studio.lingye.story.constant.enums.YesOrNoEnum;
import studio.lingye.story.model.po.User;
import studio.lingye.story.mapper.UserMapper;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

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

    @Autowired
    private IStoryService storyService;

    @Autowired
    private MultiAvatarClient multiAvatarClient;

    @Override
    public User getUniqueUser(String mobile) {
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getUserMobile, mobile);
        userQueryWrapper.lambda().eq(User::getIsDelete, YesOrNoEnum.NO.getCode());
        return getOne(userQueryWrapper);
    }

    @Override
    public void register(User user) {
        String substring = user.getUserMobile().substring(user.getUserMobile().length() - 4);
        user.setUserName("用户" + substring);
        user.setUserAvatar(SystemConstant.DEFAULT_AVATAR);
        user.setUserCreateTime(LocalDateTime.now());
        user.setUserUpdateTime(LocalDateTime.now());
        boolean save = this.save(user);
//        if (save) {
//            storyService.join(user.getUserId(), SystemConstant.EXAMPLE_STORY_CODE);
//        }
    }

    @Override
    public void revoke(User user) {
        user.setUserName("已注销");
        user.setUserAvatar(SystemConstant.DEFAULT_AVATAR);
        user.setUserUpdateTime(LocalDateTime.now());
        user.setIsDelete(YesOrNoEnum.YES.getCode());
        this.updateById(user);
    }
}
