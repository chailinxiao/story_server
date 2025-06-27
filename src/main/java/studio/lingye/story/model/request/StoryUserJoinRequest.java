package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BaseRequest;
import studio.lingye.story.model.request.base.StoryBaseRequest;

@Data
@EqualsAndHashCode(callSuper = true)
public class StoryUserJoinRequest extends StoryBaseRequest {

    /**
     * 用户角色
     */
    private Integer suRole;

    /**
     * 用户参与度
     */
    private Integer suEngagement;

}
