package studio.lingye.story.model.response;

import lombok.Data;

@Data
public class UserResponse {

    @Data
    public static class DetailResponse{
        /**
         * 用户ID
         */
        private Long userId;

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
    }

    /**
     * 用户ID
     */
    private Long userId;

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

}
