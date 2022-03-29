package studio.lingye.story.model.request;

import lombok.Data;

@Data
public class SaveFeedbackRequest extends BaseRequest {

    private Integer type;

    private String content;
}
