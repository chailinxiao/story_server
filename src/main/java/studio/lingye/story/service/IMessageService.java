package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Message;
import studio.lingye.story.model.request.MessageRequest;
import studio.lingye.story.model.response.MessageResponse;
import studio.lingye.story.util.ResponseResult;

public interface IMessageService extends IService<Message> {

    /**
     * 分页查询
     * @param request
     * @return
     */
    ResponseResult<IPage<MessageResponse.DetailResponse>> pageList(MessageRequest.QueryRequest request);

    /**
     * 全部已读
     * @param request
     * @return
     */
    ResponseResult<Void> readAll(MessageRequest.QueryRequest request);
}
