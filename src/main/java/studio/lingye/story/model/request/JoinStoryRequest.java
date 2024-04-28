package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class JoinStoryRequest extends BaseRequest {

    private Long storyId;

    private String storyCode;

}
