package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.model.request.StoryNoteRequest;
import studio.lingye.story.model.response.StoryNoteResponse;
import studio.lingye.story.service.IStoryNoteService;
import studio.lingye.story.util.ResponseResult;

/**
 * <p>
 * 笔记信息表 前端控制器
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
@RestController
@RequestMapping("/api/story/note")
public class StoryNoteController {

    @Autowired
    private IStoryNoteService storyNoteService;

    /**
     * 加载故事内的笔记
     * @param request
     * @return
     */
    @GetMapping("pageList")
    public ResponseResult<IPage<StoryNoteResponse.DetailResponse>> pageList(StoryNoteRequest.QueryRequest request) {
       return storyNoteService.pageList(request);
    }

    /**
     * 笔记详情
     * @param request
     * @return
     */
    @GetMapping("detail")
    public ResponseResult<StoryNoteResponse.DetailResponse> detail(StoryNoteRequest.QueryRequest request) {
        return storyNoteService.detail(request);
    }

    /**
     * 发布笔记
     * @param request
     * @return
     */
    @PostMapping("publish")
    public ResponseResult<Void> publish(StoryNoteRequest.PublishRequest request) {
        return storyNoteService.publish(request);
    }

}
