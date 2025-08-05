package studio.lingye.story.model.response;

import lombok.Data;

public class StoryScheduleResponse {

    @Data
    public static class DetailResponse {

        private Long ssId;

        private Long ssStoryId;

        private String ssTitle;

    }

}
