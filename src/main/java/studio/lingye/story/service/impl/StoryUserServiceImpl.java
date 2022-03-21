package studio.lingye.story.service.impl;

import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.mapper.StoryUserMapper;
import studio.lingye.story.service.IStoryUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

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

}
