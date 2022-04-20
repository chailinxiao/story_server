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
 * 故事成员表
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class StoryUser extends Model {

    private static final long serialVersionUID = 1L;

    /**
     * 故事ID
     */
    @TableId(value = "su_id", type = IdType.AUTO)
    private Long suId;

    private Long suStoryId;

    private Long suUserId;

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
