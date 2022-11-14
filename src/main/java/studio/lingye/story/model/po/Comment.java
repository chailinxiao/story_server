package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
public class Comment extends Model {

    private static final long serialVersionUID = 1L;

    /**
     * 评论ID
     */
    @TableId(value = "comment_id", type = IdType.AUTO)
    private Long commentId;

    /**
     * 用户ID
     */
    private Long commentUserId;

    /**
     * 笔记ID
     */
    private Long commentNoteId;

    /**
     * 评论类型
     * 0-笔记 1-评论
     */
    private Integer commentType;

    /**
     * 目标评论ID
     */
    private Long commentTargetId;

    /**
     * 目标用户ID
     */
    private Long commentTargetUserId;

    private String commentContent;

    private Integer commentReplyCount;

    private Integer commentLikeCount;

    /**
     * 创建时间
     */
    private LocalDateTime commentCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime commentUpdateTime;

}
