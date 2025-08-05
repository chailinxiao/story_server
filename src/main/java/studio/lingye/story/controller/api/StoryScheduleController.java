package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import studio.lingye.story.model.request.StoryScheduleRequest;
import studio.lingye.story.model.response.StoryScheduleResponse;
import studio.lingye.story.service.IStoryScheduleService;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

@RestController
@RequestMapping("/api/story/schedule")
public class StoryScheduleController {

    @Autowired
    private IStoryScheduleService storyScheduleService;

    /**
     * 加载故事内的相册
     */
    @GetMapping("pageList")
    public ResponseResult<IPage<StoryScheduleResponse.DetailResponse>> pageList(StoryScheduleRequest.QueryRequest request) {
        return storyScheduleService.pageList(request);
    }

    /**
     * 加载故事内的相册
     */
    @GetMapping("getList")
    public ResponseResult<List<StoryScheduleResponse.DetailResponse>> getList(StoryScheduleRequest.QueryRequest request) {
        return storyScheduleService.getList(request);
    }

    /**
     * 保存事件行程
     * @param request
     * @return
     */
    @PostMapping("save")
    public ResponseResult<Void> save(StoryScheduleRequest.SaveRequest request) {
        return storyScheduleService.saveStorySchedule(request);
    }

    /**
     * 删除事件行程
     */
    @DeleteMapping("remove")
    public ResponseResult<Void> remove(StoryScheduleRequest.QueryRequest request) {
        return storyScheduleService.removeStorySchedule(request);
    }

}
