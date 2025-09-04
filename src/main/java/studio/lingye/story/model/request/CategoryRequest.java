package studio.lingye.story.model.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;
import studio.lingye.story.model.request.base.BaseRequest;

public class CategoryRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    @ApiModel("查询分类")
    public static class QueryRequest extends BasePageRequest {

        @ApiModelProperty("分类ID")
        private Long categoryId;

        @ApiModelProperty("类型")
        private Integer categoryType;

    }

}
