package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.mapper.StoryMapper;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.service.IStoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.service.IStoryUserService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.NumUtil;

import java.time.LocalDateTime;
import java.util.Date;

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

        Date now = new Date();
        long sourceCode = Long.parseLong( story.getStoryAdminId() + now.getTime() / 1000 + "");
        String code = NumUtil.customBase(sourceCode);

        story.setStoryCode(code);
        super.saveOrUpdate(story);
        return save;
    }

}
