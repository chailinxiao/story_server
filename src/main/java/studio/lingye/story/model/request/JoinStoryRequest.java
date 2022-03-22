package studio.lingye.story.model.request;

public class JoinStoryRequest extends BaseRequest {

    private Long storyId;

    public Long getStoryId() {
        return storyId;
    }

    public void setStoryId(Long storyId) {
        this.storyId = storyId;
    }
}
