package studio.lingye.story.model.request;

import lombok.Data;

@Data
public class ChangeMobileRequest extends BaseRequest {

    private String mobile;

    private String code;

}
