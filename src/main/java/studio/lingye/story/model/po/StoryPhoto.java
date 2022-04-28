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
 * 故事照片表
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class StoryPhoto extends Model {

    private static final long serialVersionUID = 1L;

    /**
     * 故事ID
     */
    @TableId(value = "sp_id", type = IdType.AUTO)
    private Long spId;

    private Long spStoryId;

    private Long spUserId;

    private String spUrl;

    private String spMd5;

    private Integer spWidth;

    private Integer spHeight;

    private Long spSize;

    /**
     * 创建时间
     */
    private LocalDateTime spCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime spUpdateTime;


}
