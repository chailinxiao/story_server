package studio.lingye.story.model.response;

import lombok.Data;

public class CategoryResponse {

    @Data
    public static class DetailResponse {
        /**
         * ID
         */
        private Long categoryId;

        /**
         * 用户昵称
         */
        private Long categoryUserId;

        /**
         * 用户密码
         */
        private String categoryName;

        /**
         * 用户性别 0-报名 1-男 2-女
         */
        private Integer categoryCount;
    }

}
