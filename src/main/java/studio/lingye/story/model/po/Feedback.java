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
 * 用户反馈表
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-29
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class Feedback extends Model {

    private static final long serialVersionUID = 1L;

    /**
     * 反馈ID
     */
    @TableId(value = "fb_id", type = IdType.AUTO)
    private Long fbId;

    /**
     * 用户ID
     */
    private Long fbUserId;

    /**
     * 反馈类型
     */
    private Integer fbType;

    /**
     * 反馈内容
     */
    private String fbContent;

    /**
     * 创建时间
     */
    private LocalDateTime fbCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime fbUpdateTime;


}
