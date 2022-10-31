package studio.lingye.story.model.request;

import studio.lingye.story.model.request.base.BaseNoteRequest;

public class CommentNoteRequest extends BaseNoteRequest {

    private String content;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

}
