package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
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
public class Story extends BaseEntity {

    /**
     * 故事ID
     */
    @TableId(value = "story_id", type = IdType.AUTO)
    private Long storyId;

    /**
     * 管理员ID
     */
    private Long storyAdminId;

    /**
     * 故事要求码
     */
    private String storyCode;

    /**
     * 故事封面
     */
    private String storyCover;

    /**
     * 故事名称
     */
    private String storyName;

    /**
     * 故事描述
     */
    private String storyDesc;

    /**
     * 故事标签名称
     */
    private String storyLocation;

    /**
     * 故事类型
     */
    private Integer storyType;

    /**
     * 故事是否只读
     */
    private Integer storyReadonly;

    /**
     * 故事开始事件
     */
    private LocalDateTime storyBeginTime;

    /**
     * 创建时间
     */
    private LocalDateTime storyCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime storyUpdateTime;


}
