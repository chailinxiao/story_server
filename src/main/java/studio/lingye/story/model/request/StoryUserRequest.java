package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.StoryBaseRequest;

public class StoryUserRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class JoinRequest extends StoryBaseRequest {

        /**
         * 用户角色
         */
        private Integer suRole;

        /**
         * 用户参与度
         */
        private Integer suEngagement;

    }

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class QuitRequest extends StoryBaseRequest {

    }

}
