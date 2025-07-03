package studio.lingye.story.model.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StoryNoteResponse {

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

    private Integer isLike;

    private UserResponse userInfo;
}
