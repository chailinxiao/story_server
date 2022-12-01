package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class PublishNoteRequest extends BaseRequest {

    private Long id;

    private Integer type;

    private String title;

    private String content;

    private Long storyId;

    private String img;

    private Integer showToSquare;

}
