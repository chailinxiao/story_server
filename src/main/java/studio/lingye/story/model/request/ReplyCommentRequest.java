package studio.lingye.story.model.request;

import studio.lingye.story.model.request.base.BaseNoteRequest;

public class ReplyCommentRequest extends BaseNoteRequest {

    private String content;

    private Long commentId;

    private Long targetUserId;

    public Long getTargetUserId() {
        return targetUserId;
    }

    public void setTargetUserId(Long targetUserId) {
        this.targetUserId = targetUserId;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Long getCommentId() {
        return commentId;
    }

    public void setCommentId(Long commentId) {
        this.commentId = commentId;
    }
}
