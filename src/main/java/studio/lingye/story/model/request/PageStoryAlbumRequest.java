package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;

@Data
@EqualsAndHashCode(callSuper = true)
public class PageStoryAlbumRequest extends BasePageRequest {

    private Long storyId;

}
