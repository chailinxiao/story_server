package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class ChangeMobileRequest extends BaseRequest {

    private String mobile;

    private String code;

}
