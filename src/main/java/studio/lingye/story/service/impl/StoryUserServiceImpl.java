package studio.lingye.story.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import studio.lingye.story.converter.StoryUserConverter;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.manager.StoryManager;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.mapper.StoryUserMapper;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.StoryUserPageMoreStoryRequest;
import studio.lingye.story.model.request.StoryUserPageMoreUserRequest;
import studio.lingye.story.model.request.StoryUserRequest;
import studio.lingye.story.model.response.StoryResponse;
import studio.lingye.story.model.response.StoryUserResponse;
import studio.lingye.story.service.IFriendService;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.service.IStoryUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.service.IUserService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 故事成员表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
@Service
public class StoryUserServiceImpl extends ServiceImpl<StoryUserMapper, StoryUser> implements IStoryUserService {

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IUserService userService;

    @Autowired
    private IFriendService friendService;

    @Autowired
    private StoryManager storyManager;

    @Autowired
    private StoryUserConverter storyUserConverter;

    @Override
    public ResponseResult<IPage<StoryResponse>> pageMoreStory(StoryUserPageMoreStoryRequest request) {
        if (request.getTargetUserId() == null) {
            request.setTargetUserId(request.getUserId());
        }
        IPage<StoryUser> page = new Page<>(request.getPageNum(), request.getPageSize());
        QueryWrapper<StoryUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StoryUser::getSuUserId, request.getTargetUserId());
        queryWrapper.lambda().in(CollUtil.isNotEmpty(request.getRoleTypes()), StoryUser::getSuRole, request.getRoleTypes());
        if (request.getEngagementStart() != null && request.getEngagementEnd() != null) {
            queryWrapper.lambda().between(StoryUser::getSuEngagement, request.getEngagementStart(), request.getEngagementEnd());
        }
        queryWrapper.lambda().orderByDesc(StoryUser::getSuStoryBeginTime);
        IPage<StoryUser> pageList = this.getBaseMapper().selectPage(page, queryWrapper);
        IPage<StoryResponse> storyResponseIPage = storyManager.storyUser2DetailPage(pageList);
        return ResponseResult.success(storyResponseIPage);
    }

    @Override
    public ResponseResult<IPage<StoryUserResponse>> pageMoreUser(StoryUserPageMoreUserRequest request) {
        // 分页查询用户
        Page<StoryUser> page = new Page<>(request.getPageNum(), request.getPageSize());
        QueryWrapper<StoryUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StoryUser::getSuStoryId, request.getStoryId());
        queryWrapper.lambda().orderByDesc(StoryUser::getSuCreateTime);
        IPage<StoryUser> iPage = this.getBaseMapper().selectPage(page, queryWrapper);
        // 查询用户详细信息
        Set<Long> collect = iPage.getRecords().stream().map(StoryUser::getSuUserId).collect(Collectors.toSet());
        Map<Long, User> userMap;
        if (!CollectionUtils.isEmpty(collect)) {
            QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
            userQueryWrapper.lambda().in(User::getUserId, collect);
            List<User> users = userService.getBaseMapper().selectList(userQueryWrapper);
            userMap = users.stream().collect(Collectors.toMap(User::getUserId, Function.identity()));
        } else {
            userMap = new HashMap<>();
        }
        IPage<StoryUserResponse> convert = iPage.convert(e -> {
            StoryUserResponse response = storyUserConverter.entity2Response(e);
            if (userMap.containsKey(e.getSuUserId())) {
                User user = userMap.get(e.getSuUserId());
                response.setUserAvatar(user.getUserAvatar());
                response.setUserName(user.getUserName());
            }
            return response;
        });
        return ResponseResult.success(convert);
    }

    @Override
    public ResponseResult<Void> join(StoryUserRequest.JoinRequest request) {
        // 查询事件信息
        Story story = storyService.getById(request.getStoryId());
        if (story == null) {
            throw new CodeMessageException(MessageCode.STORY_NOT_FOUND);
        }
        // 查询是否在事件中
        QueryWrapper<StoryUser> suCountQueryWrapper = new QueryWrapper<>();
        suCountQueryWrapper.lambda().eq(StoryUser::getSuStoryId, request.getStoryId());
        suCountQueryWrapper.lambda().eq(StoryUser::getSuUserId, request.getUserId());
        int count = this.count(suCountQueryWrapper);
        if (count > 0) {
            throw new CodeMessageException(MessageCode.STORY_USER_EXIST);
        }
        // 查询事件中的所有成员
        QueryWrapper<StoryUser> suQueryWrapper = new QueryWrapper<>();
        suQueryWrapper.lambda().eq(StoryUser::getSuStoryId, request.getStoryId());
        List<StoryUser> list = this.list(suQueryWrapper);
        // 加入事件
        StoryUser storyUser = storyUserConverter.joinRequest2Entity(request);
        storyUser.setSuStoryBeginTime(story.getStoryBeginTime());
        storyUser.setSuCreateTime(LocalDateTime.now());
        storyUser.setSuCreateTime(LocalDateTime.now());
        this.save(storyUser);
        // 好友关系
        friendService.createFriend(storyUser, list);
        return ResponseResult.success();
    }

    @Override
    @Transactional
    public ResponseResult<Void> quit(StoryUserRequest.QuitRequest request) {
        QueryWrapper<StoryUser> storyUserQueryWrapper = new QueryWrapper<>();
        storyUserQueryWrapper.lambda().eq(StoryUser::getSuStoryId, request.getStoryId());
        List<StoryUser> list = this.list(storyUserQueryWrapper);
        int index = -1;
        for (int i = 0; i < list.size(); i++) {
            StoryUser storyUser = list.get(i);
            if (storyUser.getSuUserId().equals(request.getUserId())) {
                index = i;
            }
        }
        if (index == -1) {
            throw new CodeMessageException(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        StoryUser storyUser = list.remove(index);
        friendService.removeFriend(storyUser, list);
        this.removeById(storyUser.getSuId());
        return ResponseResult.success();
    }

}
