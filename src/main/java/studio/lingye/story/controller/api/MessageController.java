package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.model.request.MessageRequest;
import studio.lingye.story.model.response.MessageResponse;
import studio.lingye.story.service.IMessageService;
import studio.lingye.story.util.ResponseResult;

@Api(tags = "系统消息")
@RestController
@RequestMapping("api/message")
public class MessageController {

    @Autowired
    private IMessageService messageService;

    /**
     * 加载故事内的笔记
     * @param request
     * @return
     */
    @ApiOperation("分页查询消息列表")
    @GetMapping("pageList")
    public ResponseResult<IPage<MessageResponse.DetailResponse>> pageList(MessageRequest.QueryRequest request) {
        return messageService.pageList(request);
    }

    @ApiOperation("全部已读")
    @PostMapping("readAll")
    public ResponseResult<Void> readAll(MessageRequest.QueryRequest request) {
        return messageService.readAll(request);
    }

}
