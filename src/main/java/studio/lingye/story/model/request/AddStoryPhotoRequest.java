package studio.lingye.story.model.request;

public class AddStoryPhotoRequest extends BaseRequest {

    private Long storyId;

    private String photoStr;

    public Long getStoryId() {
        return storyId;
    }

    public void setStoryId(Long storyId) {
        this.storyId = storyId;
    }

    public String getPhotoStr() {
        return photoStr;
    }

    public void setPhotoStr(String photoStr) {
        this.photoStr = photoStr;
    }
}
