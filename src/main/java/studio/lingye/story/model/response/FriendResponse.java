package studio.lingye.story.model.response;

import lombok.Data;

public class FriendResponse {

    @Data
    public static class DetailResponse {

        /**
         * 故事ID
         */
        private Long friendId;

        /**
         * 我的ID
         */
        private Long mineUserId;

        /**
         * 朋友ID
         */
        private Long friendUserId;

        /**
         * 总
         */
        private Integer friendEngagement;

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
         * 用户头像
         */
        private String userBrief;
    }

}
