package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

@Data
@EqualsAndHashCode(callSuper = true)
public class Category extends BaseEntity {

    /**
     * ID
     */
    @TableId(type = IdType.AUTO)
    private Long categoryId;

    /**
     * 用户昵称
     */
    private Long categoryUserId;

    /**
     * 用户密码
     */
    private String categoryName;

    /**
     * 用户性别 0-报名 1-男 2-女
     */
    private Integer categoryCount;

}
