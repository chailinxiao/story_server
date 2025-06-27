package studio.lingye.story.model.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StoryUserResponse {

    /**
     * 故事ID
     */
    private Long suId;

    /**
     * 故事ID
     */
    private Long suStoryId;

    /**
     * 用户ID
     */
    private Long suUserId;

    /**
     * 用户手机号
     */
    private String userMobile;

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 用户性别 0-报名 1-男 2-女
     */
    private Integer userSex;

    /**
     * 用户头像
     */
    private String userAvatar;

    /**
     * 用户角色
     */
    private Integer suRole;

    /**
     * 用户参与度
     */
    private Integer suEngagement;


    /**
     * 创建时间
     */
    private LocalDateTime suCreateTime;

}
