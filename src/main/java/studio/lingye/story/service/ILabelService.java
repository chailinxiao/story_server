package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Label;
import studio.lingye.story.model.request.LabelPageMoreRequest;
import studio.lingye.story.model.response.LabelResponse;
import studio.lingye.story.util.ResponseResult;

public interface ILabelService extends IService<Label> {

    /**
     * 分页查询
     * @param request
     * @return
     */
    ResponseResult<IPage<LabelResponse>> pageMore(LabelPageMoreRequest request);

}
