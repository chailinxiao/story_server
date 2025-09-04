package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("分类")
public class Category extends BaseEntity {

    @TableId(type = IdType.AUTO)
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

}
