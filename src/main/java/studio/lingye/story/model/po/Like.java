package studio.lingye.story.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@Accessors(chain = true)
@TableName(value = "`like`")
public class Like extends Model {

    private static final long serialVersionUID = 1L;

    /**
     * 评论ID
     */
    @TableId(value = "like_id", type = IdType.AUTO)
    private Long likeId;

    /**
     * 用户ID
     */
    private Long likeUserId;

    /**
     * 点赞类型
     * 0-笔记 1-评论
     */
    private Integer likeType;

    /**
     * 目标ID
     */
    private Long likeTargetId;

    /**
     * 创建时间
     */
    private LocalDateTime likeCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime likeUpdateTime;

}
