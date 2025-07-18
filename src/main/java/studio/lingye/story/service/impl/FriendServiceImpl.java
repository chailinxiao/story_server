package studio.lingye.story.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.converter.FriendConverter;
import studio.lingye.story.mapper.FriendMapper;
import studio.lingye.story.model.po.Friend;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.FriendRequest;
import studio.lingye.story.model.response.FriendResponse;
import studio.lingye.story.service.IFriendService;
import studio.lingye.story.service.IStoryUserService;
import studio.lingye.story.service.IUserService;
import studio.lingye.story.util.ResponseResult;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

@Service
public class FriendServiceImpl extends ServiceImpl<FriendMapper, Friend> implements IFriendService {

    @Autowired
    private IUserService userService;

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private FriendConverter friendConverter;

    @Override
    public ResponseResult<IPage<FriendResponse.DetailResponse>> getPageList(FriendRequest.QueryRequest request) {
        // 分页查询朋友
        QueryWrapper<Friend> queryWrapper = buildQueryWrapper(request);
        IPage<Friend> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()), queryWrapper);
        // 查询详细信息
        Set<Long> userIdSet = page.getRecords().stream().map(Friend::getFriendUserId).collect(Collectors.toSet());
        Map<Long, User> userMap = new HashMap<>();
        if (CollUtil.isNotEmpty(userIdSet)) {
            List<User> users = userService.getBaseMapper().selectBatchIds(userIdSet);
            userMap = users.stream().collect(Collectors.toMap(User::getUserId, k -> k));
        }
        // 组装
        Map<Long, User> finalUserMap = userMap;
        IPage<FriendResponse.DetailResponse> convert = page.convert(e -> {
            FriendResponse.DetailResponse detailResponse = friendConverter.entity2DetailResponse(e);
            User user = finalUserMap.get(e.getFriendUserId());
            if (user != null) {
                detailResponse.setUserName(user.getUserName());
                detailResponse.setUserAvatar(user.getUserAvatar());
                detailResponse.setUserBrief(user.getUserBrief());
            }
            return detailResponse;
        });
        return ResponseResult.success(convert);
    }

    @Override
    @Transactional
    public void createFriend(StoryUser mine, List<StoryUser> storyUserList) {
        Set<Long> friendUserIdList = storyUserList.stream().map(StoryUser::getSuUserId).collect(Collectors.toSet());
        if (CollUtil.isEmpty(friendUserIdList)) {
            return;
        }

        QueryWrapper<Friend> mineQueryWrapper = new QueryWrapper<>();
        mineQueryWrapper.lambda().eq(Friend::getMineUserId, mine.getSuUserId());
        mineQueryWrapper.lambda().in(Friend::getFriendUserId, friendUserIdList);
        List<Friend> mineFriendList = this.list(mineQueryWrapper);
        Map<Long, Friend> mineFriendMap = mineFriendList.stream().collect(Collectors.toMap(Friend::getFriendUserId, k -> k));
        List<Friend> finalMineFriendList = new ArrayList<>();
        storyUserList.forEach(e -> {
            Friend friend = mineFriendMap.get(e.getSuUserId());
            if (friend == null) {
                friend = new Friend();
                friend.setMineUserId(mine.getSuUserId());
                friend.setFriendUserId(e.getSuUserId());
                friend.setFriendEngagement(0);
            }
            friend.setFriendEngagement(e.getSuEngagement() + mine.getSuEngagement() + friend.getFriendEngagement());
            finalMineFriendList.add(friend);
            // 单向关系
            Friend copy = friendConverter.copy(friend);
            copy.setMineUserId(e.getSuUserId());
            copy.setFriendUserId(mine.getSuUserId());
            finalMineFriendList.add(copy);
        });
        QueryWrapper<Friend> deleteMineQueryWrapper = new QueryWrapper<>();
        deleteMineQueryWrapper.lambda().eq(Friend::getMineUserId, mine.getSuUserId());
        deleteMineQueryWrapper.lambda().in(Friend::getFriendUserId, friendUserIdList);
        this.remove(deleteMineQueryWrapper);
        QueryWrapper<Friend> deleteFriendQueryWrapper = new QueryWrapper<>();
        deleteFriendQueryWrapper.lambda().eq(Friend::getFriendUserId, mine.getSuUserId());
        deleteFriendQueryWrapper.lambda().in(Friend::getMineUserId, friendUserIdList);
        this.remove(deleteFriendQueryWrapper);
        this.saveBatch(finalMineFriendList);
    }

    @Transactional
    @Override
    public void removeFriend(StoryUser mine, List<StoryUser> storyUserList) {
        Set<Long> friendUserIdList = storyUserList.stream().map(StoryUser::getSuUserId).collect(Collectors.toSet());
        if (CollUtil.isEmpty(friendUserIdList)) {
            return;
        }

        QueryWrapper<Friend> mineQueryWrapper = new QueryWrapper<>();
        mineQueryWrapper.lambda().eq(Friend::getMineUserId, mine.getSuUserId());
        mineQueryWrapper.lambda().in(Friend::getFriendUserId, friendUserIdList);
        List<Friend> mineFriendList = this.list(mineQueryWrapper);
        Map<Long, Friend> mineFriendMap = mineFriendList.stream().collect(Collectors.toMap(Friend::getFriendUserId, k -> k));
        List<Friend> finalMineFriendList = new ArrayList<>();
        storyUserList.forEach(e -> {
            Friend friend = mineFriendMap.get(e.getSuUserId());
            if (friend != null) {
                friend.setFriendEngagement(friend.getFriendEngagement() - e.getSuEngagement() - mine.getSuEngagement());
                finalMineFriendList.add(friend);
                // 单向关系
                Friend copy = friendConverter.copy(friend);
                copy.setMineUserId(e.getSuUserId());
                copy.setFriendUserId(mine.getSuUserId());
                finalMineFriendList.add(copy);
            }
        });
        QueryWrapper<Friend> deleteMineQueryWrapper = new QueryWrapper<>();
        deleteMineQueryWrapper.lambda().eq(Friend::getMineUserId, mine.getSuUserId());
        deleteMineQueryWrapper.lambda().in(Friend::getFriendUserId, friendUserIdList);
        this.remove(deleteMineQueryWrapper);
        QueryWrapper<Friend> deleteFriendQueryWrapper = new QueryWrapper<>();
        deleteFriendQueryWrapper.lambda().eq(Friend::getFriendUserId, mine.getSuUserId());
        deleteFriendQueryWrapper.lambda().in(Friend::getMineUserId, friendUserIdList);
        this.remove(deleteFriendQueryWrapper);
        this.saveBatch(finalMineFriendList);
    }

    @Transactional
    @Override
    public void createFriendByUser(Long userId) {
        int pageNum = 1;
        int pageSize = 100;
        boolean hasMore = true;
        Map<Long, Integer> friendScore = new HashMap<>();
        while (hasMore) {
            QueryWrapper<StoryUser> suQueryWrapper = new QueryWrapper<>();
            suQueryWrapper.lambda().eq(StoryUser::getSuUserId, userId);
            suQueryWrapper.lambda().orderByAsc(StoryUser::getSuId);
            IPage<StoryUser> page = storyUserService.page(new Page<>(pageNum, pageSize), suQueryWrapper);
            if (page.getRecords().size() < pageSize) {
                hasMore = false;
            }
            pageNum++;
            page.getRecords().forEach(e -> {
                QueryWrapper<StoryUser> suAllQueryWrapper = new QueryWrapper<>();
                suAllQueryWrapper.lambda().eq(StoryUser::getSuStoryId, e.getSuStoryId());
                List<StoryUser> list = storyUserService.list(suAllQueryWrapper);
                AtomicReference<Integer> mineScore = new AtomicReference<>(0);
                list.forEach(storyUser -> {
                    if (storyUser.getSuUserId().equals(userId)) {
                        mineScore.set(storyUser.getSuEngagement());
                    }
                });
                list.forEach(storyUser -> {
                    if (storyUser.getSuUserId().equals(userId)) {
                        return;
                    }
                    Integer i = friendScore.computeIfAbsent(storyUser.getSuUserId(), k -> 0);
                    friendScore.put(storyUser.getSuUserId(), i + storyUser.getSuEngagement() + mineScore.get());
                });
            });
        }

        List<Friend> friendList = new ArrayList<>();
        for (Map.Entry<Long, Integer> longIntegerEntry : friendScore.entrySet()) {
            Friend friend = new Friend();
            friend.setMineUserId(userId);
            friend.setFriendUserId(longIntegerEntry.getKey());
            friend.setFriendEngagement(longIntegerEntry.getValue());
            friendList.add(friend);
        }
        QueryWrapper<Friend> friendQueryWrapper = new QueryWrapper<>();
        friendQueryWrapper.lambda().eq(Friend::getMineUserId, userId);
        this.remove(friendQueryWrapper);
        this.saveBatch(friendList);
    }

    private QueryWrapper<Friend> buildQueryWrapper (FriendRequest.QueryRequest request) {
        QueryWrapper<Friend> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Friend::getMineUserId, request.getUserId());
        return queryWrapper;
    }

}
