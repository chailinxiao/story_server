package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import studio.lingye.story.model.request.*;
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
    @GetMapping("pageStoryList")
    public ResponseResult<IPage<StoryUserResponse.DetailStoryResponse>> pageStoryList(StoryUserRequest.QueryRequest request) {
        return storyUserService.pageStoryList(request);
    }

    /**
     * 查询事件内的用户
     * @param request
     * @return
     */
    @GetMapping("pageUserList")
    public ResponseResult<IPage<StoryUserResponse.DetailUserResponse>> pageUserList(StoryUserRequest.QueryRequest request) {
        return storyUserService.pageUserList(request);
    }


    /**
     * 详情
     * @param request
     * @return
     */
    @GetMapping("detail")
    public ResponseResult<StoryUserResponse.DetailStoryResponse> detail(StoryUserRequest.QueryRequest request) {
        return storyUserService.detail(request);
    }

    /**
     * 创建故事
     * @param request
     * @return
     */
    @PostMapping("save")
    public ResponseResult<Void> save(StoryUserRequest.SaveRequest request) {
        return storyUserService.saveStory(request);
    }

    @PostMapping("setGroup")
    public ResponseResult<Void> setGroup(StoryUserRequest.SaveRequest request) {
        return storyUserService.setGroup(request);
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
