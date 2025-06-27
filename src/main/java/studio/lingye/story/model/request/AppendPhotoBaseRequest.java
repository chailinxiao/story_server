package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.StoryAlbumBaseRequest;

@Data
@EqualsAndHashCode(callSuper = true)
public class AppendPhotoBaseRequest extends StoryAlbumBaseRequest {

    private String img;

}
