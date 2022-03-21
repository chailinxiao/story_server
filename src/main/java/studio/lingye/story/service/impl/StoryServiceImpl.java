package studio.lingye.story.service.impl;

import studio.lingye.story.model.po.Story;
import studio.lingye.story.mapper.StoryMapper;
import studio.lingye.story.service.IStoryService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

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

}
