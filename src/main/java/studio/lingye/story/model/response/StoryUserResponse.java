package studio.lingye.story.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
public class StoryUserResponse {

    @Data
    public static class DetailStoryResponse {

        /**
         * 故事ID
         */
        private Long suId;

        /**
         * 用户ID
         */
        private Long suUserId;

        /**
         * 用户角色
         */
        private Integer suRole;

        /**
         * 用户参与度
         */
        private Integer suEngagement;

        private Long storyId;

        private String storyCode;

        private String storyCover;

        private String storyName;

        private String storyDesc;

        private String storyLocation;

        private Long storyType;

        private String categoryName;

        private String storyTypeStr;

        private Date storyBeginTime;

        private Long userNumber;

        private List<StoryUserResponse.DetailUserResponse> userList;

    }

    @Data
    public static class DetailUserResponse {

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
         * 用户角色
         */
        private Integer suRole;

        /**
         * 用户参与度
         */
        private Integer suEngagement;

        /**
         * 冗余相册开始时间
         */
        private LocalDateTime suStoryBeginTime;

        /**
         * 创建时间
         */
        private LocalDateTime suCreateTime;


        private String userAvatar;

        private String userName;

    }

}
