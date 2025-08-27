package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("分组")
@TableName(value = "`group`")
public class Group extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @ApiModelProperty("ID")
    private Long groupId;

    @ApiModelProperty("用户昵称")
    private Long groupUserId;

    @ApiModelProperty("分组图标")
    private String groupIcon;

    @ApiModelProperty("分组名称")
    private String groupName;

    @ApiModelProperty("分组数量")
    private Integer groupCount;

}
