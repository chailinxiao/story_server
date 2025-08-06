package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;
import studio.lingye.story.model.request.base.BaseRequest;

public class StoryNoteRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class QueryRequest extends BasePageRequest {

        private Long noteId;

        private Long storyId;

        private Long targetUserId;

        private Integer visibility;

    }

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class PublishRequest extends BaseRequest {

        private Long id;

        private Integer type;

        private String title;

        private String content;

        private Long storyId;

        private Integer visibility;

    }

}
