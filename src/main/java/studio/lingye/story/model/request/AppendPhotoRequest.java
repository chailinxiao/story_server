package studio.lingye.story.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BaseStoryAlbumRequest;

@Data
@EqualsAndHashCode(callSuper = true)
public class AppendPhotoRequest extends BaseStoryAlbumRequest {

    private String img;

}
