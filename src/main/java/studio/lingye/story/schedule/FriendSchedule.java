package studio.lingye.story.schedule;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import studio.lingye.story.model.po.User;
import studio.lingye.story.service.IFriendService;
import studio.lingye.story.service.IUserService;

@Component
public class FriendSchedule {

    @Autowired
    private IFriendService friendService;

    @Autowired
    private IUserService userService;

//    @Scheduled(initialDelay = 1, fixedRate = Long.MAX_VALUE)
    public void reBuildFriend() {
        int pageNum = 1;
        int pageSize = 100;
        boolean hasMore = true;
        while (hasMore) {
            QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
            userQueryWrapper.lambda().orderByAsc(User::getUserId);
            IPage<User> page = userService.page(new Page<>(pageNum, pageSize), userQueryWrapper);
            if (page.getRecords().size() < pageSize) {
                hasMore = false;
            }
            pageNum++;
            page.getRecords().forEach(e -> {
                friendService.createFriendByUser(e.getUserId());
            });
        }
    }

}
