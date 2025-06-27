package studio.lingye.story.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class StoryResponse {

    private Long storyId;

    private String storyName;

    private String storyDesc;

    private String storyCover;

    private String storyCode;

    private LocalDateTime storyBeginTime;

    private Long userNumber;

    private List<StoryUserResponse> userList;

    private Integer noteNumber;

    private Integer albumNumber;

}
