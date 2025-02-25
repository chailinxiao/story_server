package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
@EqualsAndHashCode(callSuper = true)
public class PageSearchStoryRequest extends BasePageRequest {

    private String code;

}
