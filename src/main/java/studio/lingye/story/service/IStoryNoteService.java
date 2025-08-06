package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import studio.lingye.story.model.po.StoryNote;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.request.StoryNoteRequest;
import studio.lingye.story.model.response.StoryNoteResponse;
import studio.lingye.story.util.ResponseResult;

/**
 * <p>
 * 笔记信息表 服务类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
public interface IStoryNoteService extends IService<StoryNote> {

    /**
     * 加载更多笔记
     * @param request
     * @return
     */
    ResponseResult<IPage<StoryNoteResponse.DetailResponse>> pageList(StoryNoteRequest.QueryRequest request);

    /**
     * 笔记详情
     * @param request
     * @return
     */
    ResponseResult<StoryNoteResponse.DetailResponse> detail(StoryNoteRequest.QueryRequest request);

    /**
     * 发布笔记
     * @param request
     * @return
     */
    ResponseResult<Void> publish(StoryNoteRequest.PublishRequest request);


}
