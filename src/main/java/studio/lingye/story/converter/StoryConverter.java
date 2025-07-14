package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.request.StoryCreateRequest;
import studio.lingye.story.model.response.StoryResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StoryConverter {

    @Mappings({
            @Mapping(target = "storyAdminId", source = "userId"),
            @Mapping(target = "storyCover", source = "cover"),
            @Mapping(target = "storyName", source = "name"),
            @Mapping(target = "storyDesc", source = "desc"),
            @Mapping(target = "storyLocation", source = "location"),
            @Mapping(target = "storyType", source = "type"),
            @Mapping(target = "storyCreateTime", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "storyUpdateTime", expression = "java(java.time.LocalDateTime.now())")
    })
    Story createStoryRequest2Story(StoryCreateRequest request);

    List<StoryResponse> storyPo2ResponseList(List<Story> list);

    StoryResponse storyPo2Response(Story story);

}
