package studio.lingye.story.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.mapper.StoryFriendMapper;
import studio.lingye.story.model.po.StoryFriend;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.service.IStoryFriendService;
import studio.lingye.story.service.IStoryUserService;

import java.util.*;

@Service
public class StoryFriendServiceImpl extends ServiceImpl<StoryFriendMapper, StoryFriend> implements IStoryFriendService {

    @Autowired
    private IStoryUserService storyUserService;

    @Transactional
    @Override
    public void rebuild(Long storyId) {
        QueryWrapper<StoryUser> suQueryWrapper = new QueryWrapper<>();
        suQueryWrapper.lambda().eq(StoryUser::getSuStoryId, storyId);
        List<StoryUser> storyUserList = storyUserService.list(suQueryWrapper);
        if (CollUtil.isEmpty(storyUserList) || storyUserList.size() < 2) {
            return;
        }
        List<StoryFriend> sfList = new ArrayList<>();
        storyUserList.forEach(e -> {
            storyUserList.forEach(x -> {
                if (!Objects.equals(e.getSuUserId(), x.getSuUserId())) {
                    int total = x.getSuEngagement() + e.getSuEngagement();
                    StoryFriend sf = new StoryFriend();
                    sf.setSfStoryId(storyId);
                    sf.setSfMineId(e.getSuUserId());
                    sf.setSfFriendId(x.getSuUserId());
                    sf.setSfEngagement(total);
                    sfList.add(sf);
                }
            });
        });
        QueryWrapper<StoryFriend> sfQueryWrapper = new QueryWrapper<>();
        sfQueryWrapper.lambda().eq(StoryFriend::getSfStoryId, storyId);
        this.remove(sfQueryWrapper);
        this.saveBatch(sfList);
    }
}
