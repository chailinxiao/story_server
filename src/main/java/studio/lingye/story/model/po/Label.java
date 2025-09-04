package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("标签")
public class Label extends BaseEntity {

    @TableId(type = IdType.AUTO)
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
