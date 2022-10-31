package studio.lingye.story.model.request;

import studio.lingye.story.model.request.base.BaseRequest;

public class RemoveNoteRequest extends BaseRequest {

    private Long noteId;

    public Long getNoteId() {
        return noteId;
    }

    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }
}
