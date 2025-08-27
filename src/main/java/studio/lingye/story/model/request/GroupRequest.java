package studio.lingye.story.model.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;
import studio.lingye.story.model.request.base.BaseRequest;

public class GroupRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    @ApiModel("查询实体")
    public static class QueryRequest extends BasePageRequest {

        @ApiModelProperty("")
        private Long groupId;

    }


    @Data
    @EqualsAndHashCode(callSuper = true)
    @ApiModel("保存实体")
    public static class SaveRequest extends BaseRequest {

        @ApiModelProperty("")
        private Long groupId;

        @ApiModelProperty("")
        private String groupIcon;

        @ApiModelProperty("")
        private String groupName;

    }

}
