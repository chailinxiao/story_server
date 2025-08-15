package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Label;
import studio.lingye.story.model.request.LabelRequest;
import studio.lingye.story.model.response.LabelResponse;
import studio.lingye.story.util.ResponseResult;

public interface ILabelService extends IService<Label> {

    /**
     * 分页查询
     * @param request
     * @return
     */
    ResponseResult<IPage<LabelResponse.DetailResponse>> pageList(LabelRequest.QueryRequest request);

    /**
     * 保存事件行程
     * @param saveRequest
     * @return
     */
    ResponseResult<Void> saveLabel(LabelRequest.SaveRequest saveRequest);

    /**
     * 删除
     * @param queryRequest
     * @return
     */
    ResponseResult<Void> removeLabel(LabelRequest.QueryRequest queryRequest);
}
