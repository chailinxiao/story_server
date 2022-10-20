package studio.lingye.story.model.request;

import lombok.Data;

@Data
public class CreateStoryRequest extends BaseRequest {

    private String cover;

    private Integer type;

    private String name;

    private String desc;

    private Long beginTime;

}
