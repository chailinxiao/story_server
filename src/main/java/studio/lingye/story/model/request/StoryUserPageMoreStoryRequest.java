package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class StoryUserPageMoreStoryRequest extends BasePageRequest {

    private Long storyId;

    private Long targetUserId;

    private List<Integer> roleTypes;

    private Integer engagementStart;

    private Integer engagementEnd;

}
