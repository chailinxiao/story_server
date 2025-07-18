package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Friend;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.FriendRequest;
import studio.lingye.story.model.response.FriendResponse;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

public interface IFriendService extends IService<Friend> {

    /**
     * 获取分页列表
     * @param request
     * @return
     */
    ResponseResult<IPage<FriendResponse.DetailResponse>> getPageList(FriendRequest.QueryRequest request);

    /**
     * 创建好友关系
     * @param mine
     * @param storyUserList
     */
    void createFriend(StoryUser mine, List<StoryUser> storyUserList);

    /**
     * 删除好友关系
     * @param mine
     * @param storyUserList
     */
    void removeFriend(StoryUser mine, List<StoryUser> storyUserList);

    /**
     * 重建个人的好友关系
     * @param userId
     */
    void createFriendByUser(Long userId);

}
