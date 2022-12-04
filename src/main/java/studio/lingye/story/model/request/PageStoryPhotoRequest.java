package studio.lingye.story.model.request;

import studio.lingye.story.model.request.base.BasePageRequest;

public class PageStoryPhotoRequest extends BasePageRequest {

    private Long storyId;

    public Long getStoryId() {
        return storyId;
    }

    public void setStoryId(Long storyId) {
        this.storyId = storyId;
    }

}
