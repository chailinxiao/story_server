package studio.lingye.story.model.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

public class LabelResponse {

    @Data
    @ApiModel("")
    public static class DetailResponse {

        @ApiModelProperty("ID")
        private Long labelId;

        @ApiModelProperty("标签名称")
        private String labelName;

        @ApiModelProperty("标签图片")
        private String labelCover;

        @ApiModelProperty("标签描述")
        private String labelDesc;

        @ApiModelProperty("标签数量")
        private Integer labelCount;

    }

}
