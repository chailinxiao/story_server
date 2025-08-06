package studio.lingye.story.service;

import studio.lingye.story.model.po.Feedback;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.request.FeedbackRequest;
import studio.lingye.story.util.ResponseResult;

/**
 * <p>
 * 用户反馈表 服务类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-29
 */
public interface IFeedbackService extends IService<Feedback> {

    /**
     * 保存反馈
     * @param request
     * @return
     */
    ResponseResult<Void> saveFeedback(FeedbackRequest.SaveRequest request);

}
