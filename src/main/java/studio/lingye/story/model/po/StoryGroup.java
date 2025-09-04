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
@ApiModel("事件中的成员")
public class StoryGroup extends BaseEntity {

    @TableId(value = "su_id", type = IdType.AUTO)
    @ApiModelProperty("ID")
    private Long sgId;

    @ApiModelProperty("用户ID")
    private Long sgUserId;

    @ApiModelProperty("故事ID")
    private Long sgStoryId;

    @ApiModelProperty("用户ID")
    private Long sgGroupId;

}
