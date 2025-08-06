package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.model.request.FeedbackRequest;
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

    @PostMapping("save")
    public ResponseResult<Void> save(FeedbackRequest.SaveRequest request) {
        return feedbackService.saveFeedback(request);
    }

}
