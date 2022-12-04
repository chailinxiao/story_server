package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class ForgetPasswordRequest extends BaseRequest {

    private String password;

    private String code;

}
