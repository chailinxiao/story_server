package studio.lingye.story.model.request.base;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BaseStoryRequest extends BaseRequest {

    private Long storyId;

}
