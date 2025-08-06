package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import studio.lingye.story.client.avatar.MultiAvatarClient;
import studio.lingye.story.constant.SystemConstant;
import studio.lingye.story.constant.enums.YesOrNoEnum;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.model.po.User;
import studio.lingye.story.mapper.UserMapper;
import studio.lingye.story.model.request.UserRequest;
import studio.lingye.story.model.response.UserResponse;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.service.IUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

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
    @Autowired
    private UserConverter userConverter;

    @Override
    public ResponseResult<Void> saveUser(UserRequest.SaveRequest request) {
        User user = this.getById(request.getUserId());
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        User forUpdate = new User();
        forUpdate.setUserId(user.getUserId());
        forUpdate.setUserUpdateTime(LocalDateTime.now());
        if (request.getUserSex() != null) {
            forUpdate.setUserSex(request.getUserSex());
        }
        if (StringUtils.isNotBlank(request.getUserName())) {
            forUpdate.setUserName(request.getUserName());
        }
        if (StringUtils.isNotBlank(request.getUserAvatar())) {
            forUpdate.setUserAvatar(request.getUserAvatar());
        }
        if (StringUtils.isNotBlank(request.getUserBrief())) {
            forUpdate.setUserBrief(request.getUserBrief());
        }
        boolean update = this.updateById(forUpdate);
        if (!update) {
            return ResponseResult.error(MessageCode.SERVICE_ERROR);
        }
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<UserResponse.DetailResponse> detail(UserRequest.QueryRequest request) {
        if (request.getTargetUserId() == null) {
            request.setTargetUserId(request.getUserId());
        }
        User user = this.getById(request.getTargetUserId());
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        UserResponse.DetailResponse detailResponse = userConverter.entity2DetailResponse(user);
        return ResponseResult.success(detailResponse);
    }

    @Override
    public ResponseResult<Void> revoke(UserRequest.ForgetPasswordRequest request) {
        User user = this.getById(request.getUserId());
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        if (!DigestUtils.md5Hex(request.getPassword()).equals(user.getUserPassword())) {
            return ResponseResult.error(MessageCode.SERVICE_USER_PASSWORD_ERROR);
        }
        user.setUserName("已注销");
        user.setUserAvatar(SystemConstant.DEFAULT_AVATAR);
        user.setUserUpdateTime(LocalDateTime.now());
        user.setIsDelete(YesOrNoEnum.YES.getCode());
        this.updateById(user);
        return ResponseResult.success();
    }

    @Override
    public void register(User user) {
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().eq(User::getLoginName, user.getLoginName());
        int count = this.count(userQueryWrapper);
        if (count > 0) {
            throw new CodeMessageException(MessageCode.SERVICE_USER_EXIST);
        }
        user.setUserName(user.getLoginName());
        user.setUserAvatar(SystemConstant.DEFAULT_AVATAR);
        user.setUserCreateTime(LocalDateTime.now());
        user.setUserUpdateTime(LocalDateTime.now());
        boolean save = this.save(user);
//        if (save) {
//            storyService.join(user.getUserId(), SystemConstant.EXAMPLE_STORY_CODE);
//        }
    }

}
