package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;
import studio.lingye.story.model.request.base.BaseRequest;

import java.util.List;

public class StoryUserRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class QueryRequest extends BasePageRequest {

        private Long storyId;

        private Long targetUserId;

        private List<Integer> roleTypes;

        private Integer engagementStart;

        private Integer engagementEnd;

    }

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class SaveRequest extends BaseRequest {

        private Long saId;

        private Long saStoryId;

        private Long saStoryScheduleId;

        private String saTitle;

        private String saDesc;

        private String saLabel;

        private String saCover;

        private String spaListStr;
    }



    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class JoinRequest extends BaseRequest {

        private Long storyId;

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
    public static class QuitRequest extends BaseRequest {

        private Long storyId;

    }

}
