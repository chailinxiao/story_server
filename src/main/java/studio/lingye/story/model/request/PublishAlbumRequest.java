package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class PublishAlbumRequest extends BaseRequest {

    private Long id;

    private Integer type;

    private String title;

    private Long storyId;

    private String img;

}
