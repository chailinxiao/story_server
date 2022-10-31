package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class SaveFeedbackRequest extends BaseRequest {

    private Integer type;

    private String content;
}
