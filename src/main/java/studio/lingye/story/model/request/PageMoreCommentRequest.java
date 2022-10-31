package studio.lingye.story.model.request;

import studio.lingye.story.model.request.base.BasePageRequest;

public class PageMoreCommentRequest extends BasePageRequest {

    private Long noteId;

    public Long getNoteId() {
        return noteId;
    }

    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }
}
