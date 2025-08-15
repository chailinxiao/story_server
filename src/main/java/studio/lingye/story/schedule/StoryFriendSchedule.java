package studio.lingye.story.schedule;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.service.IStoryFriendService;
import studio.lingye.story.service.IStoryService;

@Component
public class StoryFriendSchedule {

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IStoryFriendService storyFriendService;

    @Scheduled(cron = "0 0 23 * * ?")
    public void reBuildFriend() {
        int pageNum = 1;
        int pageSize = 100;
        boolean hasMore = true;
        while (hasMore) {
            QueryWrapper<Story> userQueryWrapper = new QueryWrapper<>();
            userQueryWrapper.lambda().orderByAsc(Story::getStoryId);
            IPage<Story> page = storyService.page(new Page<>(pageNum, pageSize), userQueryWrapper);
            if (page.getRecords().size() < pageSize) {
                hasMore = false;
            }
            pageNum++;
            page.getRecords().forEach(e -> {
                storyFriendService.rebuild(e.getStoryId());
            });
        }
    }

}
