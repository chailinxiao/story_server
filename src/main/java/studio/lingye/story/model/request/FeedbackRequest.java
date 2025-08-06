package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BaseRequest;

public class FeedbackRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class SaveRequest extends BaseRequest {

        private Integer type;

        private String content;

    }

}
