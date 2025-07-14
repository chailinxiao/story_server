package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
@EqualsAndHashCode(callSuper = true)
public class StoryCreateRequest extends BaseRequest {

    private String cover;

    private String name;

    private String desc;

    private String location;

    private Long beginTime;

    private Integer type;

}
