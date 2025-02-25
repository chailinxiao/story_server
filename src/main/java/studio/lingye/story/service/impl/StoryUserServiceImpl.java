package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.mapper.StoryUserMapper;
import studio.lingye.story.model.po.User;
import studio.lingye.story.service.IStoryUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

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

    /**
     * 分页查询故事成员
     * @param page
     * @param storyId
     * @return
     */
    @Override
    public IPage<User> pageByStoryId(IPage<User> page, Long storyId) {
        return this.baseMapper.pageByStoryId(page, storyId);
    }

}
