package studio.lingye.story.model.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;
import studio.lingye.story.model.request.base.BaseRequest;

public class StoryMessageRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class QueryRequest extends BasePageRequest {

        private Long saId;

        private Long saStoryId;

        private Integer messageStatus;

    }


    @Data
    @EqualsAndHashCode(callSuper = true)
    @ApiModel("处理消息")
    public static class ProcessRequest extends BasePageRequest {

        @ApiModelProperty("消息ID")
        private Long smId;

        @ApiModelProperty("目标ID")
        private Long targetId;

        @ApiModelProperty("目标状态")
        private Integer targetStatus;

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
