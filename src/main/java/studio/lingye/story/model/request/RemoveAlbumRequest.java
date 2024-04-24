package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class RemoveAlbumRequest extends BaseRequest {

    private Long albumId;

}
