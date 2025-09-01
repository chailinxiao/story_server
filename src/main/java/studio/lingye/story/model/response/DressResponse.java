package studio.lingye.story.model.response;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

public class DressResponse {

    @Data
    public static class DetailResponse {

        @ApiModelProperty(value = "Id")
        private Long dressId;

        @ApiModelProperty(value = "父ID")
        private Long dressCategoryId;

        @ApiModelProperty(value = "名字")
        private String dressName;

        @ApiModelProperty(value = "图片")
        private String dressImage;
    }

}
