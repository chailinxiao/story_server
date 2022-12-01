package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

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
@Accessors(chain = true)
public class Story extends Model {

    private static final long serialVersionUID = 1L;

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
     * 故事名称
     */
    private String storyName;

    private String storyCode;

    private Integer storyType;

    private String storyTagName;

    private String storyDesc;

    /**
     * 故事封面
     */
    private String storyCover;

    private Integer storyReadonly;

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
