package studio.lingye.story.model.request;

public class QuitStoryRequest extends BaseRequest {

    private Long storyId;

    public Long getStoryId() {
        return storyId;
    }

    public void setStoryId(Long storyId) {
        this.storyId = storyId;
    }
}
