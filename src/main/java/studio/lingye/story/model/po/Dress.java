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
@ApiModel("装扮")
public class Dress extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "Id")
    private Long dressId;

    @ApiModelProperty(value = "父ID")
    private Long dressCategoryId;

    @ApiModelProperty(value = "名字")
    private String dressName;

    @ApiModelProperty(value = "图片")
    private String dressImage;

}
