package studio.lingye.story.model.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class AlbumResponse {

    private Long albumId;

    private Long albumStoryId;

    /**
     * 用户ID
     */
    private Long albumUserId;

    /**
     * 笔记标题
     */
    private String albumTitle;

    /**
     * 笔记图片列表
     */
    private String albumImg;

    private LocalDateTime albumBeginTime;

    /**
     * 创建时间
     */
    private LocalDateTime albumCreateTime;

    /**
     * 更新时间
     */
    private LocalDateTime albumUpdateTime;

}
