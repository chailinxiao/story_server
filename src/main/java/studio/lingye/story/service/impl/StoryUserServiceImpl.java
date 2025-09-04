package studio.lingye.story.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import cn.jiguang.sdk.api.PushApi;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.query.MPJQueryWrapper;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import studio.lingye.story.constant.enums.*;
import studio.lingye.story.converter.StoryUserConverter;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.model.po.*;
import studio.lingye.story.mapper.StoryUserMapper;
import studio.lingye.story.model.request.StoryMessageRequest;
import studio.lingye.story.model.request.StoryUserRequest;
import studio.lingye.story.model.response.StoryUserResponse;
import studio.lingye.story.service.*;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.NumUtil;
import studio.lingye.story.util.ResponseResult;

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
    private ICategoryService categoryService;

    @Autowired
    private IDressService dressService;

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IUserService userService;

    @Autowired
    private IStoryMessageService storyMessageService;

    @Autowired
    private IStoryFriendService storyFriendService;

    @Autowired
    private IStoryGroupService storyGroupService;

    @Autowired
    private StoryUserConverter storyUserConverter;

    @Override
    public ResponseResult<IPage<StoryUserResponse.DetailStoryResponse>> pageStoryList(StoryUserRequest.QueryRequest request) {
        if (request.getTargetUserId() == null) {
            request.setTargetUserId(request.getUserId());
        }
        IPage<StoryUser> page = new Page<>(request.getPageNum(), request.getPageSize());
        IPage<StoryUser> pageList;
        if (request.getGroupId() != null) {
            MPJLambdaWrapper<StoryUser> mpjLambdaWrapper = new MPJLambdaWrapper<StoryUser>();
            mpjLambdaWrapper.selectAll(StoryUser.class);
            mpjLambdaWrapper.rightJoin(StoryGroup.class, on -> on.eq(StoryGroup::getSgStoryId, StoryUser::getSuStoryId).eq(StoryGroup::getSgUserId, StoryUser::getSuUserId));
            mpjLambdaWrapper.eq(request.getTargetUserId() != null, StoryUser::getSuUserId, request.getTargetUserId());
            mpjLambdaWrapper.eq(request.getStoryId() != null, StoryUser::getSuStoryId, request.getStoryId());
            mpjLambdaWrapper.eq(request.getGroupId() != null, StoryGroup::getSgGroupId, request.getGroupId());
            mpjLambdaWrapper.in(CollUtil.isNotEmpty(request.getRoleTypes()), StoryUser::getSuRole, request.getRoleTypes());
            if (request.getEngagementStart() != null && request.getEngagementEnd() != null) {
                mpjLambdaWrapper.between(StoryUser::getSuEngagement, request.getEngagementStart(), request.getEngagementEnd());
            }
            mpjLambdaWrapper.eq(StoryUser::getSuStatus, StoryUserStatusEnum.PASS.getCode());
            mpjLambdaWrapper.orderByDesc(StoryUser::getSuStoryBeginTime);
            pageList = this.getBaseMapper().selectPage(page, mpjLambdaWrapper);
        } else {
            QueryWrapper<StoryUser> storyUserQueryWrapper = buildQueryWrapper(request);
            storyUserQueryWrapper.lambda().eq(StoryUser::getSuStatus, StoryUserStatusEnum.PASS.getCode());
            storyUserQueryWrapper.lambda().orderByDesc(StoryUser::getSuStoryBeginTime);
            pageList = this.getBaseMapper().selectPage(page, storyUserQueryWrapper);
        }
        List<StoryUserResponse.DetailStoryResponse> detailStoryResponseList = toDetailStoryResponseList(pageList.getRecords());
        Map<Long, StoryUserResponse.DetailStoryResponse> detailStoryResponseMap = detailStoryResponseList.stream().collect(Collectors.toMap(StoryUserResponse.DetailStoryResponse::getSuId, e -> e));
        IPage<StoryUserResponse.DetailStoryResponse> convert = pageList.convert(e -> {
            return detailStoryResponseMap.get(e.getSuId());
        });
        return ResponseResult.success(convert);
    }

    @Override
    public ResponseResult<IPage<StoryUserResponse.DetailUserResponse>> pageUserList(StoryUserRequest.QueryRequest request) {
        // 分页查询用户
        Page<StoryUser> page = new Page<>(request.getPageNum(), request.getPageSize());
        QueryWrapper<StoryUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StoryUser::getSuStoryId, request.getStoryId());
        queryWrapper.lambda().eq(StoryUser::getSuStatus, StoryUserStatusEnum.PASS.getCode());
        queryWrapper.lambda().orderByAsc(StoryUser::getCreateTime);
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
        IPage<StoryUserResponse.DetailUserResponse> convert = iPage.convert(e -> {
            StoryUserResponse.DetailUserResponse response = storyUserConverter.entity2DetailUserResponse(e);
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
    public ResponseResult<StoryUserResponse.DetailStoryResponse> detail(StoryUserRequest.QueryRequest request) {
        if (request.getTargetUserId() == null) {
            request.setTargetUserId(request.getUserId());
        }
        QueryWrapper<StoryUser> queryWrapper = buildQueryWrapper(request);
        List<StoryUser> list = this.list(queryWrapper);
        if (CollUtil.isEmpty(list)) {
            return ResponseResult.error(MessageCode.STORY_NOT_FOUND);
        }
        List<StoryUserResponse.DetailStoryResponse> detailStoryResponseList = toDetailStoryResponseList(list);
        return ResponseResult.success(detailStoryResponseList.get(0));
    }

    @Transactional
    @Override
    public ResponseResult<Void> saveStory(StoryUserRequest.SaveRequest request) {
        Story story = storyUserConverter.saveRequest2Entity(request);
        if (StrUtil.isNotEmpty(request.getStoryBeginTimeStr())) {
            Date storyBeginTime = DateUtil.parseDate(request.getStoryBeginTimeStr());
            story.setStoryBeginTime(storyBeginTime);
        }
        if (story.getStoryId() == null) {
            story.setStoryAdminId(request.getUserId());
            storyService.save(story);
            // 成员
            StoryUser storyUser = new StoryUser();
            storyUser.setSuStoryId(story.getStoryId());
            storyUser.setSuUserId(story.getStoryAdminId());
            storyUser.setSuStoryBeginTime(story.getStoryBeginTime());
            this.save(storyUser);
            // 邀请码
            Date now = new Date();
            long sourceCode = Long.parseLong( story.getStoryAdminId() + now.getTime() / 1000 + "");
            String code = NumUtil.customBase(sourceCode);
            story.setStoryCode(code);
        }
        storyService.saveOrUpdate(story);


        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> setGroup(StoryUserRequest.SaveRequest request) {
        Story story = storyService.getById(request.getStoryId());
        if (story == null) {
            throw new CodeMessageException(MessageCode.STORY_NOT_FOUND);
        }
        // 添加分组
        QueryWrapper<StoryGroup> storyGroupQueryWrapper = new QueryWrapper<>();
        storyGroupQueryWrapper.lambda().eq(StoryGroup::getSgUserId, request.getUserId());
        storyGroupQueryWrapper.lambda().eq(StoryGroup::getSgStoryId, story.getStoryId());
        storyGroupService.remove(storyGroupQueryWrapper);
        if (StrUtil.isNotEmpty(request.getGroupIds())) {
            List<StoryGroup> storyGroupList = new ArrayList<>();
            for (String s : request.getGroupIds().split(",")) {
                StoryGroup storyGroup = new StoryGroup();
                storyGroup.setSgUserId(request.getUserId());
                storyGroup.setSgStoryId(story.getStoryId());
                storyGroup.setSgGroupId(Long.valueOf(s));
                storyGroupList.add(storyGroup);
            }
            storyGroupService.saveBatch(storyGroupList);
        }
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> join(StoryUserRequest.JoinRequest request) {
        User user = userService.getById(request.getUserId());
        if (user == null) {
            throw new CodeMessageException(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        // 查询事件信息
        QueryWrapper<Story> storyQueryWrapper = new QueryWrapper<>();
        storyQueryWrapper.lambda().eq(Story::getStoryCode, request.getStoryCode());
        Story story = storyService.getOne(storyQueryWrapper);
        if (story == null) {
            throw new CodeMessageException(MessageCode.STORY_NOT_FOUND);
        }
        // 查询是否在事件中
        QueryWrapper<StoryUser> suCountQueryWrapper = new QueryWrapper<>();
        suCountQueryWrapper.lambda().eq(StoryUser::getSuStoryId, story.getStoryId());
        suCountQueryWrapper.lambda().eq(StoryUser::getSuUserId, request.getUserId());
        int count = this.count(suCountQueryWrapper);
        if (count > 0) {
            throw new CodeMessageException(MessageCode.STORY_USER_EXIST);
        }
        // 加入事件
        StoryUser storyUser = storyUserConverter.joinRequest2Entity(request);
        storyUser.setSuStoryId(story.getStoryId());
        storyUser.setSuEngagement(100);
        storyUser.setSuStoryBeginTime(story.getStoryBeginTime());
        storyUser.setSuStatus(StoryUserStatusEnum.WAITING.getCode());
        this.save(storyUser);
        // 查询事件中的所有成员
        QueryWrapper<StoryUser> suQueryWrapper = new QueryWrapper<>();
        suQueryWrapper.lambda().eq(StoryUser::getSuStoryId, story.getStoryId());
        List<StoryUser> list = this.list(suQueryWrapper);
        // 发送消息
        String title = user.getUserName() + " 申请加入 " + story.getStoryName();
        String content = "";
        List<StoryMessage> smList = new ArrayList<>();
        list.forEach(e -> {
            if (Objects.equals(e.getSuUserId(), request.getUserId())) {
                return;
            }
            StoryMessage sm = new StoryMessage();
            sm.setSmUserId(e.getSuUserId());
            sm.setSmStoryId(story.getStoryId());
            sm.setSmTargetId(storyUser.getSuId());
            sm.setSmType(StoryMessageTypeEnum.JOIN.getCode());
            sm.setSmTitle(title);
            sm.setSmContent(content);
            sm.setSmStatus(StoryMessageStatusEnum.UNREAD.getCode());
            sm.setSmProcessStatus(StoryMessageProcessStatusEnum.WAITING.getCode());
            smList.add(sm);
        });
        storyMessageService.send(smList);
        return ResponseResult.success();
    }

    @Override
    @Transactional
    public ResponseResult<Void> quit(StoryUserRequest.QuitRequest request) {
        // 删除成员
        QueryWrapper<StoryUser> storyUserQueryWrapper = new QueryWrapper<>();
        storyUserQueryWrapper.lambda().eq(StoryUser::getSuStoryId, request.getStoryId());
        storyUserQueryWrapper.lambda().eq(StoryUser::getSuUserId, request.getUserId());
        this.remove(storyUserQueryWrapper);
        //
        storyFriendService.rebuild(request.getStoryId());
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> process(StoryMessageRequest.ProcessRequest request) {
        StoryUser storyUser = this.getById(request.getTargetId());
        if (request.getTargetStatus() == YesOrNoEnum.YES.getCode() ) {
            storyUser.setSuStatus(StoryUserStatusEnum.PASS.getCode());
        } else {
            storyUser.setSuStatus(StoryUserStatusEnum.REJECT.getCode());
        }
        this.updateById(storyUser);
        storyFriendService.rebuild(storyUser.getSuStoryId());
        return ResponseResult.success();
    }

    private List<StoryUserResponse.DetailStoryResponse> toDetailStoryResponseList(List<StoryUser> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        List<Long> storyIdList = list.stream().map(StoryUser::getSuStoryId).collect(Collectors.toList());
        // 查询故事数据
        QueryWrapper<Story> storyQueryWrapper = new QueryWrapper<>();
        storyQueryWrapper.lambda().in(Story::getStoryId, storyIdList);
        List<Story> storyList = storyService.list(storyQueryWrapper);
        Map<Long, Story> storyMap = storyList.stream().collect(Collectors.toMap(Story::getStoryId, Function.identity()));
        // 查询贴纸
        Set<Long> dressIdSet = storyList.stream().map(Story::getDressId).collect(Collectors.toSet());
        QueryWrapper<Dress> dressQueryWrapper = new QueryWrapper<>();
        dressQueryWrapper.lambda().in(Dress::getDressId, dressIdSet);
        List<Dress> dressList = dressService.list(dressQueryWrapper);
        Map<Long, Dress> dressMap = dressList.stream().collect(Collectors.toMap(Dress::getDressId, Function.identity()));

        // 查询分类
        Set<Long> categoryIdSet = storyList.stream().map(Story::getStoryType).collect(Collectors.toSet());
        QueryWrapper<Category> categoryQueryWrapper = new QueryWrapper<>();
        categoryQueryWrapper.lambda().in(Category::getCategoryId, categoryIdSet);
        List<Category> categoryList = categoryService.list(categoryQueryWrapper);
        Map<Long, Category> categoryMap = categoryList.stream().collect(Collectors.toMap(Category::getCategoryId, Function.identity()));

        // 组装返回
        List<StoryUserResponse.DetailStoryResponse> retList = new ArrayList<>();
        list.forEach(e -> {
            Story story = storyMap.get(e.getSuStoryId());
            StoryUserResponse.DetailStoryResponse detailStoryResponse = fillDetailStoryResponse(e, story);
            Category category = categoryMap.get(story.getStoryType());
            if (category != null) {
                detailStoryResponse.setCategoryName(category.getCategoryName());
            }
            Dress dress = dressMap.get(story.getDressId());
            if (dress != null) {
                detailStoryResponse.setDressImage(dress.getDressImage());
            }
            retList.add(detailStoryResponse);
        });
        return retList;
    }

    public StoryUserResponse.DetailStoryResponse fillDetailStoryResponse(StoryUser storyUser, Story story) {
        StoryUserResponse.DetailStoryResponse detailStoryResponse = storyUserConverter.entity2DetailStoryResponse(storyUser);
        // 填充用户信息
        StoryUserRequest.QueryRequest queryRequest = new StoryUserRequest.QueryRequest();
        queryRequest.setStoryId(story.getStoryId());
        queryRequest.setPageNum(1);
        queryRequest.setPageSize(6);
        IPage<StoryUserResponse.DetailUserResponse> storyUserList = this.pageUserList(queryRequest).getData();
        // 组装返回
        detailStoryResponse.setStoryId(story.getStoryId());
        detailStoryResponse.setStoryCover(story.getStoryCover());
        detailStoryResponse.setStoryCode(story.getStoryCode());
        detailStoryResponse.setStoryName(story.getStoryName());
        detailStoryResponse.setStoryDesc(story.getStoryDesc());
        detailStoryResponse.setStoryLocation(story.getStoryLocation());
        detailStoryResponse.setStoryBeginTime(story.getStoryBeginTime());
        detailStoryResponse.setStoryType(story.getStoryType());

        detailStoryResponse.setUserList(storyUserList.getRecords());
        detailStoryResponse.setUserNumber(storyUserList.getTotal());
        return detailStoryResponse;
    }

    private QueryWrapper<StoryUser> buildQueryWrapper(StoryUserRequest.QueryRequest request) {
        QueryWrapper<StoryUser> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(request.getTargetUserId() != null, StoryUser::getSuUserId, request.getTargetUserId());
        queryWrapper.lambda().eq(request.getStoryId() != null, StoryUser::getSuStoryId, request.getStoryId());
        queryWrapper.lambda().in(CollUtil.isNotEmpty(request.getRoleTypes()), StoryUser::getSuRole, request.getRoleTypes());
        if (request.getEngagementStart() != null && request.getEngagementEnd() != null) {
            queryWrapper.lambda().between(StoryUser::getSuEngagement, request.getEngagementStart(), request.getEngagementEnd());
        }
        return queryWrapper;
    }

}
