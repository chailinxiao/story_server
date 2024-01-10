package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class UpdateStoryRequest extends BaseRequest {

    private Long id;

    private String cover;

    private Integer type;

    private String name;

    private String desc;

    private Long beginTime;

    private String tagName;

}
