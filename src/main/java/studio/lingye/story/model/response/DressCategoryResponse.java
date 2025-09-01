package studio.lingye.story.model.response;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

public class DressCategoryResponse {

    @Data
    public static class DetailResponse {

        @ApiModelProperty(value = "Id")
        private Long dcId;

        @ApiModelProperty(value = "父ID")
        private Integer dcType;

        @ApiModelProperty(value = "名字")
        private String dcName;

        @ApiModelProperty(value = "数量")
        private Integer dcCount;

        @ApiModelProperty(value = "装扮列表")
        private List<DressResponse.DetailResponse> dressList;
    }

}
