package studio.lingye.story.model.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReplyResponse {

    private Long commentId;

    /**
     * 用户ID
     */
    private Long commentUserId;

    /**
     * 笔记内容
     */
    private String commentContent;

    /**
     * 创建时间
     */
    private LocalDateTime commentCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime commentUpdateTime;

    /**
     * 评论的用户信息
     */
    private UserResponse commentUserInfo;

    /**
     * 回复的用户信息
     */
    private UserResponse replyUserInfo;

}
