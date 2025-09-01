package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

/**
 * <p>
 * 故事信息表
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "事件")
public class Story extends BaseEntity {

    @TableId(value = "story_id", type = IdType.AUTO)
    @ApiModelProperty(value = "故事ID")
    private Long storyId;

    @ApiModelProperty(value = "管理员ID")
    private Long storyAdminId;

    @ApiModelProperty(value = "故事邀请码")
    private String storyCode;

    @ApiModelProperty(value = "故事封面")
    private String storyCover;

    @ApiModelProperty(value = "故事名称")
    private String storyName;

    @ApiModelProperty(value = "故事描述")
    private String storyDesc;

    @ApiModelProperty(value = "故事地点")
    private String storyLocation;

    @ApiModelProperty(value = "故事类型")
    private Long storyType;

    @ApiModelProperty(value = "故事是否只读")
    private Integer storyReadonly;

    @ApiModelProperty(value = "故事贴纸ID")
    private Long dressId;

    @ApiModelProperty(value = "故事开始事件")
    private Date storyBeginTime;

}
