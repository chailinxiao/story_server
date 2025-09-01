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
@ApiModel("装扮分类")
public class DressCategory extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "Id")
    private Long dcId;

    @ApiModelProperty(value = "类型")
    private Integer dcType;

    @ApiModelProperty(value = "名字")
    private String dcName;

    @ApiModelProperty(value = "数量")
    private Integer dcCount;

}
