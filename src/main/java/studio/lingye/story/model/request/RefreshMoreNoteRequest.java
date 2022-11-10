package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class RefreshMoreNoteRequest extends BaseRequest {

    private Long firstId;

    private Long targetId;

    private Long storyId;

}
