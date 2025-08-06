package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.model.request.StoryUserRequest;
import studio.lingye.story.model.response.StoryUserResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StoryUserConverter {

    StoryUserResponse.DetailUserResponse entity2DetailUserResponse(StoryUser storyUser);

    StoryUserResponse.DetailStoryResponse entity2DetailStoryResponse(StoryUser storyUser);

    Story saveRequest2Entity(StoryUserRequest.SaveRequest saveRequest);

    @Mappings({
            @Mapping(target = "suUserId", source = "userId"),
            @Mapping(target = "suStoryId", source = "storyId")
    })
    StoryUser joinRequest2Entity(StoryUserRequest.JoinRequest joinRequest);

}
