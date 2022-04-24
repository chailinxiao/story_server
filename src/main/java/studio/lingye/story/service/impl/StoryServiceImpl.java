package studio.lingye.story.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.mapper.StoryMapper;
import studio.lingye.story.model.po.StoryPhoto;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.service.IStoryPhotoService;
import studio.lingye.story.service.IStoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.service.IStoryUserService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.NumUtil;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 故事信息表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
@Service
public class StoryServiceImpl extends ServiceImpl<StoryMapper, Story> implements IStoryService {

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private IStoryPhotoService storyPhotoService;

    @Transactional
    @Override
    public boolean create(Story story) {
        boolean save = super.save(story);
        StoryUser storyUser = new StoryUser();
        storyUser.setSuStoryId(story.getStoryId());
        storyUser.setSuUserId(story.getStoryAdminId());
        storyUser.setSuStoryBeginTime(story.getStoryBeginTime());
        storyUser.setSuCreateTime(LocalDateTime.now());
        storyUser.setSuCreateTime(LocalDateTime.now());
        storyUserService.save(storyUser);
        String code = story.getStoryId() + story.getStoryAdminId() + NumUtil.randomNumStr(3);
        story.setStoryCode(code);
        super.save(story);
        return save;
    }

    @Override
    public boolean join(Long userId, String storyCode) {
        Story story = super.lambdaQuery().eq(Story::getStoryCode, storyCode).one();
        if (story == null) {
            throw new CodeMessageException(MessageCode.SERVICE_ERROR);
        }
        StoryUser storyUser = new StoryUser();
        storyUser.setSuStoryId(story.getStoryId());
        storyUser.setSuUserId(userId);
        storyUser.setSuStoryBeginTime(story.getStoryBeginTime());
        storyUser.setSuCreateTime(LocalDateTime.now());
        storyUser.setSuCreateTime(LocalDateTime.now());
        return storyUserService.save(storyUser);
    }

    @Override
    public boolean quit(Long userId, Long storyId) {
        StoryUser storyUser = storyUserService.lambdaQuery()
                .eq(StoryUser::getSuStoryId, storyId)
                .eq(StoryUser::getSuUserId, userId)
                .one();
        if (storyUser == null) {
            return true;
        }
        return storyUserService.removeById(storyUser.getSuId());
    }


    @Override
    public boolean addPhoto(Long userId, Long storyId, List<String> photos) {
        List<StoryPhoto> photoList = new ArrayList<>();
        for (String s : photos) {
            StoryPhoto storyPhoto = new StoryPhoto();
            storyPhoto.setSpStoryId(storyId);
            storyPhoto.setSpUserId(userId);
            storyPhoto.setSpUrl(s);
            storyPhoto.setSpCreateTime(LocalDateTime.now());
            storyPhoto.setSpUpdateTime(LocalDateTime.now());
            photoList.add(storyPhoto);
        }
        return storyPhotoService.saveBatch(photoList);
    }
}
