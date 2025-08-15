package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.util.Date;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

/**
 * <p>
 * 故事成员表
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel("事件中的成员")
public class StoryUser extends BaseEntity {

    @TableId(value = "su_id", type = IdType.AUTO)
    @ApiModelProperty("ID")
    private Long suId;

    @ApiModelProperty("故事ID")
    private Long suStoryId;

    @ApiModelProperty("用户ID")
    private Long suUserId;

    @ApiModelProperty("用户角色")
    private Integer suRole;

    @ApiModelProperty("用户参与度")
    private Integer suEngagement;

    @ApiModelProperty("状态")
    private Integer suStatus;

    @ApiModelProperty("冗余相册开始时间")
    private Date suStoryBeginTime;

}
