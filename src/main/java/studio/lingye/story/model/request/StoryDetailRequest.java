package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.StoryBaseRequest;

@Data
@EqualsAndHashCode(callSuper = true)
public class StoryDetailRequest extends StoryBaseRequest {

    private String storyCode;

}
