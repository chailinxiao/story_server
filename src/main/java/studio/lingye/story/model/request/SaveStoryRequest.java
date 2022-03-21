package studio.lingye.story.model.request;

public class SaveStoryRequest extends BaseRequest {

    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
