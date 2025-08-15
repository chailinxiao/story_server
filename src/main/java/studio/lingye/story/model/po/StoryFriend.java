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
@ApiModel("事件中的朋友关系")
public class StoryFriend extends BaseEntity {

    @TableId(value = "sf_id", type = IdType.AUTO)
    @ApiModelProperty("ID")
    private Long sfId;

    @ApiModelProperty("我的ID")
    private Long sfStoryId;

    @ApiModelProperty("我的ID")
    private Long sfMineId;

    @ApiModelProperty("朋友ID")
    private Long sfFriendId;

    @ApiModelProperty("亲密度")
    private Integer sfEngagement;

}
