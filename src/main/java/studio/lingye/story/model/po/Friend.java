package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
public class Friend extends BaseEntity {

    /**
     * ID
     */
    @TableId(value = "friend_id", type = IdType.AUTO)
    private Long friendId;

    /**
     * 我的ID
     */
    private Long mineUserId;

    /**
     * 朋友ID
     */
    private Long friendUserId;

    /**
     * 总
     */
    private Integer friendEngagement;

    /**
     * 创建时间
     */
    private Date friendCreateTime;

    /**
     * 更新时间
     */
    private Date friendUpdateTime;

}
