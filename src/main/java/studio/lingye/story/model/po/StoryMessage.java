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
@ApiModel("系统消息")
public class StoryMessage extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @ApiModelProperty("消息ID")
    private Long smId;

    @ApiModelProperty("消息接收者ID")
    private Long smUserId;

    @ApiModelProperty("消息事件ID")
    private Long smStoryId;

    @ApiModelProperty("消息详情")
    private Long smTargetId;

    @ApiModelProperty("消息类型")
    private Integer smType;

    @ApiModelProperty("消息标题")
    private String smTitle;

    @ApiModelProperty("消息内容")
    private String smContent;

    @ApiModelProperty("消息状态")
    private Integer smStatus;

    @ApiModelProperty("消息处理状态")
    private Integer smProcessStatus;
}
