package studio.lingye.story.model.request;

public class SaveNoteRequest extends BaseRequest {

    private String content;

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
