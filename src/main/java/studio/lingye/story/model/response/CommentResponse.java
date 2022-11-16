package studio.lingye.story.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class CommentResponse {

    private Long commentId;

    /**
     * 用户ID
     */
    private Long commentUserId;

    /**
     * 笔记内容
     */
    private String commentContent;

    private Integer commentReplyCount;

    private Integer commentLikeCount;

    /**
     * 创建时间
     */
    private LocalDateTime commentCreateTime;

    /**
     * 评论的用户信息
     */
    private UserResponse commentUserInfo;

    /**
     * 回复信息
     */
    private List<ReplyResponse> replyList;

}
