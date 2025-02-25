package studio.lingye.story.model.request.base;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class BaseStoryAlbumPhotoRequest extends BaseStoryAlbumRequest {

    private Long sapId;

}
