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
@ApiModel("系统消息")
public class Message extends BaseEntity {

    @TableId(type = IdType.AUTO)
    @ApiModelProperty("消息ID")
    private Long messageId;

    @ApiModelProperty("消息接收者ID")
    private Long messageUserId;

    @ApiModelProperty("消息标题")
    private String messageTitle;

    @ApiModelProperty("消息内容")
    private String messageContent;

    @ApiModelProperty("消息链接")
    private String messageLink;

    @ApiModelProperty("消息状态")
    private Integer messageStatus;

}
