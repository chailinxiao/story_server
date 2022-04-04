package studio.lingye.story.model.request;

import lombok.Data;

@Data
public class SaveNoteRequest extends BaseRequest {

    private Long id;

    private String content;

}
