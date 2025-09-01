package studio.lingye.story.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DatePattern;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import studio.lingye.story.constant.SystemConstant;
import studio.lingye.story.constant.enums.MessageStatusEnum;
import studio.lingye.story.constant.enums.StoryUserStatusEnum;
import studio.lingye.story.constant.enums.YesOrNoEnum;
import studio.lingye.story.converter.MessageConverter;
import studio.lingye.story.converter.StoryMessageConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.model.po.*;
import studio.lingye.story.mapper.UserMapper;
import studio.lingye.story.model.request.UserRequest;
import studio.lingye.story.model.request.base.BaseRequest;
import studio.lingye.story.model.response.MessageResponse;
import studio.lingye.story.model.response.StoryFriendResponse;
import studio.lingye.story.model.response.StoryMessageResponse;
import studio.lingye.story.model.response.UserResponse;
import studio.lingye.story.service.*;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.stream.Collectors;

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
    private IMessageService messageService;

    @Autowired
    private IStoryMessageService storyMessageService;

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private IStoryAlbumService storyAlbumService;

    @Autowired
    private IStoryFriendService storyFriendService;

    @Autowired
    private ICategoryService categoryService;

    @Autowired
    private ILabelService labelService;

    @Autowired
    private UserConverter userConverter;

    @Autowired
    private MessageConverter messageConverter;

    @Autowired
    private StoryMessageConverter storyMessageConverter;

    @Override
    public ResponseResult<Void> saveUser(UserRequest.SaveRequest request) {
        User user = this.getById(request.getUserId());
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        User forUpdate = new User();
        forUpdate.setUserId(user.getUserId());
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
        this.save(user);
    }

    @Override
    public ResponseResult<UserResponse.UnreadMsgResponse> unreadMsg(BaseRequest request) {
        // 消息数据
        QueryWrapper<Message> messageQueryWrapper = new QueryWrapper<>();
        messageQueryWrapper.lambda().eq(Message::getMessageUserId, request.getUserId());
        messageQueryWrapper.lambda().orderByDesc(Message::getCreateTime);
        List<Message> messageList = messageService.list(messageQueryWrapper);
        MessageResponse.DetailResponse lastMsg = null;
        if (CollUtil.isNotEmpty(messageList)) {
            Message message = messageList.get(0);
            lastMsg = messageConverter.entity2DetailResponse(message);
        }
        messageQueryWrapper.lambda().eq(Message::getMessageStatus, MessageStatusEnum.UNREAD.getCode());
        int unreadMsgCount = messageService.count(messageQueryWrapper);
        // 事件消息数据
        QueryWrapper<StoryMessage> smQueryWrapper = new QueryWrapper<>();
        smQueryWrapper.lambda().eq(StoryMessage::getSmUserId, request.getUserId());
        smQueryWrapper.lambda().orderByDesc(StoryMessage::getCreateTime);
        List<StoryMessage> smList = storyMessageService.list(smQueryWrapper);
        StoryMessageResponse.DetailResponse lastSm = null;
        if (CollUtil.isNotEmpty(smList)) {
            StoryMessage message = smList.get(0);
            lastSm = storyMessageConverter.entity2DetailResponse(message);
        }
        smQueryWrapper.lambda().eq(StoryMessage::getSmStatus, MessageStatusEnum.UNREAD.getCode());
        int unreadSmCount = storyMessageService.count(smQueryWrapper);
        // 组装返回
        UserResponse.UnreadMsgResponse unreadMsgResponse = new UserResponse.UnreadMsgResponse();
        unreadMsgResponse.setUnreadMsgCount(unreadMsgCount);
        unreadMsgResponse.setLastMsg(lastMsg);
        unreadMsgResponse.setUnreadSmCount(unreadSmCount);
        unreadMsgResponse.setLastSm(lastSm);
        return ResponseResult.success(unreadMsgResponse);
    }

    @Override
    public ResponseResult<UserResponse.DashboardResponse> dashboard(UserRequest.DashboardRequest request) {
        // 要查询的用户列表
        Set<Long> userIdSet = new HashSet<>();
        if (StrUtil.isNotEmpty(request.getFriendIds())) {
            for (String s : request.getFriendIds().split(",")) {
                userIdSet.add(Long.valueOf(s));
            }
        }
        userIdSet.add(request.getUserId());
        // 查询共同参与的事件
        QueryWrapper<StoryUser> suQueryWrapper = new QueryWrapper<>();
        suQueryWrapper.lambda().in(StoryUser::getSuUserId, userIdSet);
        suQueryWrapper.lambda().eq(StoryUser::getSuStatus, StoryUserStatusEnum.PASS.getValue());
        suQueryWrapper.lambda().groupBy(StoryUser::getSuStoryId);
        suQueryWrapper.select("su_story_id, count(DISTINCT su_user_id) as su_engagement");
        List<StoryUser> suList = storyUserService.list(suQueryWrapper);
        List<Long> storyIdList = suList.stream().filter(e -> e.getSuEngagement() == userIdSet.size()).map(StoryUser::getSuStoryId).collect(Collectors.toList());
        int storyCount = 0;
        AtomicReference<Date> startStoryDate = new AtomicReference<>(null);
        AtomicReference<Date> endStoryDate = new AtomicReference<>(null);
        List<UserResponse.DashboardMonthItem> dashboardMonthItemList = new ArrayList<>();
        List<UserResponse.DashboardCategoryItem> dashboardCategoryItemList = new ArrayList<>();
        List<UserResponse.DashboardLabelItem> dashboardLabelItemList = new ArrayList<>();
        if (CollUtil.isNotEmpty(storyIdList)) {
            storyCount = storyIdList.size();
            // 查询事件
            QueryWrapper<Story> storyQueryWrapper = new QueryWrapper<>();
            storyQueryWrapper.lambda().in(Story::getStoryId, storyIdList);
            List<Story> storyList = storyService.list(storyQueryWrapper);
            Map<String, Map<Long, AtomicInteger>> monthInfo = new HashMap<>();
            Map<Long, AtomicInteger> categoryInfo = new HashMap<>();
            storyList.forEach(e -> {
                if (startStoryDate.get() == null || e.getStoryBeginTime().after(startStoryDate.get())) {
                    startStoryDate.set(e.getStoryBeginTime());
                }
                if (endStoryDate.get() == null || e.getStoryBeginTime().before(endStoryDate.get())) {
                    endStoryDate.set(e.getStoryBeginTime());
                }
                // 月视图下分类数量
                String format = DateUtil.format(e.getStoryBeginTime(), DatePattern.NORM_MONTH_FORMAT);
                Map<Long, AtomicInteger> monthCategoryMap = monthInfo.computeIfAbsent(format, k -> new HashMap<>());
                AtomicInteger monthCategoryCounter = monthCategoryMap.computeIfAbsent(e.getStoryType(), k -> new AtomicInteger(0));
                monthCategoryCounter.incrementAndGet();
                // 总分类数量
                AtomicInteger categoryCounter = categoryInfo.computeIfAbsent(e.getStoryType(), k -> new AtomicInteger(0));
                categoryCounter.incrementAndGet();
            });
            // 查询活动
            QueryWrapper<StoryAlbum> saQueryWrapper = new QueryWrapper<>();
            saQueryWrapper.lambda().in(StoryAlbum::getSaStoryId, storyIdList);
            saQueryWrapper.lambda().groupBy(StoryAlbum::getSaLabel);
            saQueryWrapper.select("sa_label, count(1) as sa_photo_count");
            List<StoryAlbum> saList = storyAlbumService.list(saQueryWrapper);
            // 查询用到的分类
            Set<Long> categoryIdSet = storyList.stream().map(Story::getStoryType).collect(Collectors.toSet());
            List<Category> categoryList = new ArrayList<>();
            if (CollUtil.isNotEmpty(categoryIdSet)) {
                QueryWrapper<Category> categoryQueryWrapper = new QueryWrapper<>();
                categoryQueryWrapper.lambda().in(Category::getCategoryId, categoryIdSet);
                categoryList = categoryService.list(categoryQueryWrapper);
            }
            Map<Long, Category> categoryMap = categoryList.stream().collect(Collectors.toMap(Category::getCategoryId, Function.identity()));
            // 查询用到的标签
            Set<Long> lableIdSet = saList.stream().map(StoryAlbum::getSaLabel).collect(Collectors.toSet());
            List<Label> labelList = new ArrayList<>();
            if (CollUtil.isNotEmpty(lableIdSet)) {
                QueryWrapper<Label> labelQueryWrapper = new QueryWrapper<>();
                labelQueryWrapper.lambda().in(Label::getLabelId, lableIdSet);
                labelList = labelService.list(labelQueryWrapper);
            }
            Map<Long, Label> labelMap = labelList.stream().collect(Collectors.toMap(Label::getLabelId, Function.identity()));
            // 组装月视图和分类
            for (Map.Entry<String, Map<Long, AtomicInteger>> entry : monthInfo.entrySet()) {
                List<UserResponse.DashboardCategoryItem> categoryItemList = new ArrayList<>();
                for (Map.Entry<Long, AtomicInteger> categoryEntry : entry.getValue().entrySet()) {
                    UserResponse.DashboardCategoryItem dashboardCategoryItem = new UserResponse.DashboardCategoryItem();
                    dashboardCategoryItem.setCategoryId(categoryEntry.getKey());
                    dashboardCategoryItem.setCount(categoryEntry.getValue().get());
                    Category category = categoryMap.get(categoryEntry.getKey());
                    if (category != null) {
                        dashboardCategoryItem.setCategoryName(category.getCategoryName());
                    }
                    categoryItemList.add(dashboardCategoryItem);
                }
                UserResponse.DashboardMonthItem dashboardMonthItem = new UserResponse.DashboardMonthItem();
                dashboardMonthItem.setMonthStr(entry.getKey());
                dashboardMonthItem.setCategoryList(categoryItemList);
                dashboardMonthItemList.add(dashboardMonthItem);
            }
            for (Map.Entry<Long, AtomicInteger> categoryEntry : categoryInfo.entrySet()) {
                UserResponse.DashboardCategoryItem dashboardCategoryItem = new UserResponse.DashboardCategoryItem();
                dashboardCategoryItem.setCategoryId(categoryEntry.getKey());
                dashboardCategoryItem.setCount(categoryEntry.getValue().get());
                Category category = categoryMap.get(categoryEntry.getKey());
                if (category != null) {
                    dashboardCategoryItem.setCategoryName(category.getCategoryName());
                }
                dashboardCategoryItemList.add(dashboardCategoryItem);
            }
            saList.forEach(e -> {
                UserResponse.DashboardLabelItem dashboardLabelItem = new UserResponse.DashboardLabelItem();
                dashboardLabelItem.setLabelId(e.getSaLabel());
                dashboardLabelItem.setCount(e.getSaPhotoCount());
                Label label = labelMap.get(e.getSaLabel());
                if (label != null) {
                    dashboardLabelItem.setLabelName(label.getLabelName());
                }
                dashboardLabelItemList.add(dashboardLabelItem);
            });
        }
        QueryWrapper<StoryFriend> sfQueryWrapper = new QueryWrapper<>();
        sfQueryWrapper.lambda().in(StoryFriend::getSfMineId, request.getUserId());
        sfQueryWrapper.lambda().groupBy(StoryFriend::getSfFriendId);
        sfQueryWrapper.select("sf_friend_id, sum(sf_engagement) as sf_engagement, count(1) as sf_story_id");
        List<StoryFriend> sfList = storyFriendService.list(sfQueryWrapper);
        Map<Long, User> friendMap;
        if (CollUtil.isNotEmpty(sfList)) {
            Set<Long> friendIdList = sfList.stream().map(StoryFriend::getSfFriendId).collect(Collectors.toSet());
            QueryWrapper<User> friendQueryWrapper = new QueryWrapper<>();
            friendQueryWrapper.lambda().in(User::getUserId, friendIdList);
            List<User> friendList = this.list(friendQueryWrapper);
            friendMap = friendList.stream().collect(Collectors.toMap(User::getUserId, Function.identity()));
        } else {
            friendMap = new HashMap<>();
        }
        List<StoryFriendResponse.FriendResponse> friendResponseList = new ArrayList<>();
        sfList.forEach(e -> {
            StoryFriendResponse.FriendResponse friendResponse = new StoryFriendResponse.FriendResponse();
            friendResponse.setSfFriendId(e.getSfFriendId());
            friendResponse.setSfEngagement(e.getSfEngagement());
            friendResponse.setStoryCount(e.getSfStoryId().intValue());
            User user = friendMap.get(e.getSfFriendId());
            if (user != null ) {
                friendResponse.setFriendName(user.getUserName());
                friendResponse.setFriendSex(user.getUserSex());
                friendResponse.setFriendAvatar(user.getUserAvatar());
                friendResponse.setFriendBrief(user.getUserBrief());
            }
            friendResponseList.add(friendResponse);
        });

        UserResponse.DashboardResponse dashboardResponse = new UserResponse.DashboardResponse();
        dashboardResponse.setStoryCount(storyCount);
        dashboardResponse.setStartStoryDate(startStoryDate.get());
        dashboardResponse.setEndStoryDate(endStoryDate.get());
        dashboardResponse.setMonthView(dashboardMonthItemList);
        dashboardResponse.setCategoryList(dashboardCategoryItemList);
        dashboardResponse.setLabelList(dashboardLabelItemList);
        dashboardResponse.setFriendList(friendResponseList);
        return ResponseResult.success(dashboardResponse);
    }

}
