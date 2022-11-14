package studio.lingye.story.model.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
public class UserStoryResponse {

    private Long suStoryId;

    private Long suUserId;

    private LocalDateTime suStoryBeginTime;

    private LocalDateTime suCreateTime;


    private String storyName;

    private String storyDesc;

    private String storyCover;

    private String storyCode;


    private Long storyUserNumber;

    private List<UserResponse> userList;

    private NoteResponse latestNote;

}
