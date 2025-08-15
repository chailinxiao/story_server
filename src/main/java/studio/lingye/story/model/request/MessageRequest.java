package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;
import studio.lingye.story.model.request.base.BaseRequest;

public class MessageRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class QueryRequest extends BasePageRequest {

        private Long saId;

        private Long saStoryId;

        private Integer messageStatus;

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

}
