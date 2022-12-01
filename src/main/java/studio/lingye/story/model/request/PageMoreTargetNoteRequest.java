package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BasePageRequest;

@Data
public class PageMoreTargetNoteRequest extends BasePageRequest {

    private Long targetId;

}
