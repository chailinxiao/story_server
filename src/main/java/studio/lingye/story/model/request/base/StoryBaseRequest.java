package studio.lingye.story.model.request.base;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class StoryBaseRequest extends BaseRequest {

    private Long storyId;

}
