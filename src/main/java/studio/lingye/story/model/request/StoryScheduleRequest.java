package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;
import studio.lingye.story.model.request.base.BaseRequest;

public class StoryScheduleRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class QueryRequest extends BasePageRequest {

        private Long ssId;

        private Long ssStoryId;

    }


    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class SaveRequest extends BaseRequest {

        private Long ssId;

        private Long ssStoryId;

        private String ssTitle;

    }

}
