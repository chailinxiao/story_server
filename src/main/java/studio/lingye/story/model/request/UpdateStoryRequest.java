package studio.lingye.story.model.request;

import lombok.Data;

@Data
public class UpdateStoryRequest extends BaseRequest {

    private Long storyId;

    private String storyDesc;

    private String storyName;

    private String storyCover;

}
