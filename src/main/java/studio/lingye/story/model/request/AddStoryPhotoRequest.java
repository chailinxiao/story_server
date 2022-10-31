package studio.lingye.story.model.request;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class AddStoryPhotoRequest extends BaseRequest {

    private Long storyId;

    private MultipartFile[] files;
}
