package studio.lingye.story.service;

import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.StoryFriend;

public interface IStoryFriendService extends IService<StoryFriend> {

    /**
     * 重建好友数据
     * @param storyId
     */
    void rebuild(Long storyId);

}
