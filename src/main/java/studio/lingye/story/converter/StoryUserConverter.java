package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.model.response.StoryUserResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StoryUserConverter {

    StoryUserResponse entity2Response(StoryUser storyUser);

    List<StoryUserResponse> entity2ResponseList(List<StoryUser> list);

}
