package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Message;
import studio.lingye.story.model.po.StoryMessage;
import studio.lingye.story.model.response.MessageResponse;
import studio.lingye.story.model.response.StoryMessageResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StoryMessageConverter {

    StoryMessageResponse.DetailResponse entity2DetailResponse(StoryMessage storyMessage);
    List<StoryMessageResponse.DetailResponse> entity2DetailResponseList(List<StoryMessage> list);

}
