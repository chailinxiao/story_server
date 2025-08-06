package studio.lingye.story.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import studio.lingye.story.converter.FeedbackConverter;
import studio.lingye.story.model.po.Feedback;
import studio.lingye.story.mapper.FeedbackMapper;
import studio.lingye.story.model.request.FeedbackRequest;
import studio.lingye.story.service.IFeedbackService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.util.ResponseResult;

/**
 * <p>
 * 用户反馈表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-29
 */
@Service
public class FeedbackServiceImpl extends ServiceImpl<FeedbackMapper, Feedback> implements IFeedbackService {

    @Autowired
    private FeedbackConverter feedbackConverter;

    @Override
    public ResponseResult<Void> saveFeedback(FeedbackRequest.SaveRequest request) {
        Feedback feedback = feedbackConverter.saveRequest2Entity(request);
        this.save(feedback);
        return ResponseResult.success();
    }
}
