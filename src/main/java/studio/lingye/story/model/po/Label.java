package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.po.base.BaseEntity;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
public class Label extends BaseEntity {

    /**
     * ID
     */
    @TableId(type = IdType.AUTO)
    private Long labelId;

    /**
     * 用户密码
     */
    private String labelName;

    /**
     * 用户昵称
     */
    private String labelCover;

    /**
     * 用户性别 0-报名 1-男 2-女
     */
    private String labelDesc;

    /**
     * 是否删除
     */
    private Integer isDelete;

    /**
     * 创建时间
     */
    private Date labelCreateTime;

    /**
     * 更新时间
     */
    private Date labelUpdateTime;

}
