package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import studio.lingye.story.model.po.StoryUser;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.User;

import java.util.List;

/**
 * <p>
 * 故事成员表 服务类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
public interface IStoryUserService extends IService<StoryUser> {

    /**
     * 分页查询故事成员
     * @param page
     * @param storyId
     * @return
     */
    IPage<User> pageByStoryId(IPage<User> page, Long storyId);

}
