package studio.lingye.story.model.request;

import studio.lingye.story.model.request.base.BaseRequest;

public class ListStoryUserRequest extends BaseRequest {

    private Long storyId;

    public Long getStoryId() {
        return storyId;
    }

    public void setStoryId(Long storyId) {
        this.storyId = storyId;
    }

}
