package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BasePageRequest;

@Data
public class PageMoreStoryAlbumRequest extends BasePageRequest {

    private Long storyId;

}
