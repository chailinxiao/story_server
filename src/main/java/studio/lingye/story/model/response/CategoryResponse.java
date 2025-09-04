package studio.lingye.story.model.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

public class CategoryResponse {

    @Data
    @ApiModel("详情")
    public static class DetailResponse {

        @ApiModelProperty("ID")
        private Long categoryId;

        @ApiModelProperty("父ID")
        private Long categoryParentId;

        @ApiModelProperty("类型")
        private Integer categoryType;

        @ApiModelProperty("名字")
        private String categoryName;

        @ApiModelProperty("数量")
        private Integer categoryCount;

        @ApiModelProperty(value = "装扮列表")
        private List<DressResponse.DetailResponse> dressList = new ArrayList<>();

        @ApiModelProperty("子列表")
        private List<DetailResponse> children = new ArrayList<>();

    }

}
