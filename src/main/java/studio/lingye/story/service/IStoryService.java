package studio.lingye.story.service;

import studio.lingye.story.model.po.Story;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.StoryPhoto;

import java.util.List;

/**
 * <p>
 * 故事信息表 服务类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
public interface IStoryService extends IService<Story> {

    boolean create(Story story);

    boolean join(Long userId, String storyCode);

    boolean quit(Long userId, Long storyId);

    boolean addPhoto(Long userId, Long storyId, List<StoryPhoto> photoList);

}
