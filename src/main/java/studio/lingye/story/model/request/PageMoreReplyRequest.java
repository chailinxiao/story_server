package studio.lingye.story.model.request;

import studio.lingye.story.model.request.base.BasePageRequest;

public class PageMoreReplyRequest extends BasePageRequest {

    private Long noteId;

    private Long commentId;

    public Long getCommentId() {
        return commentId;
    }

    public void setCommentId(Long commentId) {
        this.commentId = commentId;
    }

    public Long getNoteId() {
        return noteId;
    }

    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }
}
