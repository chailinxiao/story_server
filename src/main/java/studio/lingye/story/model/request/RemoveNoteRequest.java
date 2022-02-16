package studio.lingye.story.model.request;

public class RemoveNoteRequest extends BaseRequest {

    private Long noteId;

    public Long getNoteId() {
        return noteId;
    }

    public void setNoteId(Long noteId) {
        this.noteId = noteId;
    }
}
