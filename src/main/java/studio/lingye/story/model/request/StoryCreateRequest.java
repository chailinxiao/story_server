package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class StoryCreateRequest extends BaseRequest {

    private String cover;

    private Integer type;

    private String name;

    private String desc;

    private Long beginTime;

    private String tagName;

}
