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
 * 笔记信息表
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class StoryNote extends Model {

    private static final long serialVersionUID = 1L;

    /**
     * 笔记ID
     */
    @TableId(value = "note_id", type = IdType.AUTO)
    private Long noteId;

    /**
     * 用户ID
     */
    private Long noteUserId;

    /**
     * 笔记标题
     */
    private String noteTitle;

    /**
     * 笔记内容
     */
    private String noteContent;

    /**
     * 笔记图片列表
     */
    private String noteImg;

    /**
     * 笔记类型
     * 0-随笔 1-文章
     */
    private Integer noteType;

    /**
     * 故事ID
     */
    private Long noteStoryId;

    /**
     * 可见度
     */
    private Integer noteVisibility;

    private Integer noteTop;

    private Integer noteViewCount;

    private Integer noteCommentCount;

    private Integer noteLikeCount;

    /**
     * 创建时间
     */
    private LocalDateTime noteCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime noteUpdateTime;

}
