package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseNoteRequest;

@Data
public class NoteInfoRequest extends BaseNoteRequest {

    private Long targetId;

}
