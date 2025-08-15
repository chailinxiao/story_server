package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.model.request.StoryMessageRequest;
import studio.lingye.story.model.response.StoryMessageResponse;
import studio.lingye.story.service.IStoryMessageService;
import studio.lingye.story.util.ResponseResult;

@Api(tags = "事件消息")
@RestController
@RequestMapping("api/story/message")
public class StoryMessageController {

    @Autowired
    private IStoryMessageService storyMessageService;

    @ApiOperation("分页查询消息列表")
    @GetMapping("pageList")
    public ResponseResult<IPage<StoryMessageResponse.DetailResponse>> pageList(StoryMessageRequest.QueryRequest request) {
        return storyMessageService.pageList(request);
    }

    @ApiOperation("处理消息")
    @PostMapping("process")
    public ResponseResult<Void> process(StoryMessageRequest.ProcessRequest request) {
        return storyMessageService.process(request);
    }

    @ApiOperation("全部已读")
    @PostMapping("readAll")
    public ResponseResult<Void> readAll(StoryMessageRequest.QueryRequest request) {
        return storyMessageService.readAll(request);
    }

}
