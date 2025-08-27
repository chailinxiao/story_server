package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.mapper.StoryGroupMapper;
import studio.lingye.story.model.po.StoryGroup;
import studio.lingye.story.service.IStoryGroupService;

@Service
public class StoryGroupServiceImpl extends ServiceImpl<StoryGroupMapper, StoryGroup> implements IStoryGroupService {
}
