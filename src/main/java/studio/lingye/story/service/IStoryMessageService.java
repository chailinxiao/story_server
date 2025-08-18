package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.StoryMessage;
import studio.lingye.story.model.request.StoryMessageRequest;
import studio.lingye.story.model.response.StoryMessageResponse;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

public interface IStoryMessageService extends IService<StoryMessage> {

    /**
     * 分页查询
     * @param request
     * @return
     */
    ResponseResult<IPage<StoryMessageResponse.DetailResponse>> pageList(StoryMessageRequest.QueryRequest request);

    /**
     * 处理消息
     * @param request
     * @return
     */
    ResponseResult<Void> process(StoryMessageRequest.ProcessRequest request);

    /**
     * 全部已读
     * @param request
     * @return
     */
    ResponseResult<Void> readAll(StoryMessageRequest.QueryRequest request);


    void send(List<StoryMessage> list);

}
