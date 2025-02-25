package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.JoinStoryRequest;
import studio.lingye.story.model.request.PageStoryUserRequest;
import studio.lingye.story.model.request.QuitStoryRequest;
import studio.lingye.story.model.response.UserResponse;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.service.IStoryUserService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

@RestController
@RequestMapping("/api/story/user")
public class StoryUserController {

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private UserConverter userConverter;

    @PostMapping("pageUser")
    public ResponseResult<List<UserResponse>> listUser(PageStoryUserRequest request) {
        if (request.getPageNum() == null) {
            request.setPageNum(1);
        }
        Page<User> page = new Page<>(request.getPageNum(), request.getPageSize());
        IPage<User> iPage = storyUserService.pageByStoryId(page, request.getStoryId());
        return ResponseResult.success(userConverter.userPoList2Response(iPage.getRecords()));
    }

    /**
     * 加入故事
     * @param request
     * @return
     */
    @PostMapping("join")
    public ResponseResult<Void> join(JoinStoryRequest request) {
        Story story = storyService.lambdaQuery().eq(Story::getStoryCode, request.getStoryCode()).one();
        if (story == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        storyService.join(request.getUserId(), story.getStoryId());
        return ResponseResult.success();
    }

    /**
     * 退出
     * @param request
     * @return
     */
    @PostMapping("quit")
    public ResponseResult<Void> quit(QuitStoryRequest request) {
        storyService.quit(request.getStoryId(), request.getUserId());
        return ResponseResult.success();
    }

}
