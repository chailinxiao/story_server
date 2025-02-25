package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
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
public class StoryUser extends BaseEntity {

    /**
     * 故事ID
     */
    @TableId(value = "su_id", type = IdType.AUTO)
    private Long suId;

    /**
     * 故事ID
     */
    private Long suStoryId;

    /**
     * 用户ID
     */
    private Long suUserId;

    /**
     * 用户角色
     */
    private Integer suRole;

    /**
     * 用户参与度
     */
    private Integer suEngagement;

    /**
     * 冗余相册开始时间
     */
    private LocalDateTime suStoryBeginTime;

    /**
     * 创建时间
     */
    private LocalDateTime suCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime suUpdateTime;


}
