package studio.lingye.story.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class StoryResponse {

    @Data
    public static class DetailResponse {
        private Long storyId;

        private String storyCode;

        private String storyCover;

        private String storyName;

        private String storyDesc;

        private String storyLocation;

        private String storyType;

        private String storyTypeStr;

        private LocalDateTime storyBeginTime;

        private Long userNumber;

        private List<StoryUserResponse> userList;

        private Integer noteNumber;

        private Integer albumNumber;
    }

}
