package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import studio.lingye.story.model.request.*;
import studio.lingye.story.model.response.StoryResponse;
import studio.lingye.story.model.response.StoryUserResponse;
import studio.lingye.story.service.IStoryUserService;
import studio.lingye.story.util.ResponseResult;

@RestController
@RequestMapping("/api/story/user")
public class StoryUserController {

    @Autowired
    private IStoryUserService storyUserService;

    /**
     * 加载更多事件
     * @param request
     * @return
     */
    @GetMapping("pageMoreStory")
    public ResponseResult<IPage<StoryResponse>> pageMoreStory(StoryUserPageMoreStoryRequest request) {
        if (request.getLastId() == null) {
            request.setLastId(0L);
        }
        return storyUserService.pageMoreStory(request);
    }

    @GetMapping("pageMoreUser")
    public ResponseResult<IPage<StoryUserResponse>> pageMoreUser(StoryUserPageMoreUserRequest request) {
        if (request.getPageNum() == null) {
            request.setPageNum(1);
        }
        return storyUserService.pageMoreUser(request);
    }

    /**
     * 加入故事
     * @param request
     * @return
     */
    @PostMapping("join")
    public ResponseResult<Void> join(StoryUserRequest.JoinRequest request) {
        return storyUserService.join(request);
    }

    /**
     * 退出
     * @param request
     * @return
     */
    @DeleteMapping("quit")
    public ResponseResult<Void> quit(StoryUserRequest.QuitRequest request) {
        return storyUserService.quit(request);
    }

}
