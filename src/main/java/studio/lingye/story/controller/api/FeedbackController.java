package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.converter.FeedbackConverter;
import studio.lingye.story.model.po.Feedback;
import studio.lingye.story.model.request.SaveFeedbackRequest;
import studio.lingye.story.service.IFeedbackService;
import studio.lingye.story.util.ResponseResult;

/**
 * <p>
 * 用户反馈表 前端控制器
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-29
 */
@RestController
@RequestMapping("api/feedback")
public class FeedbackController {

    @Autowired
    private IFeedbackService feedbackService;

    @Autowired
    private FeedbackConverter feedbackConverter;

    @PostMapping("save")
    public ResponseResult<Void> save(SaveFeedbackRequest request) {
        Feedback feedback = feedbackConverter.saveRequest2po(request);
        feedbackService.save(feedback);
        return ResponseResult.success();
    }

}
