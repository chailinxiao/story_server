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
            @Mapping(target = "storyName", source = "name"),
            @Mapping(target = "storyType", source = "type"),
            @Mapping(target = "storyTagName", source = "tagName"),
            @Mapping(target = "storyDesc", source = "desc"),
            @Mapping(target = "storyCover", source = "cover"),
            @Mapping(target = "storyCreateTime", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "storyUpdateTime", expression = "java(java.time.LocalDateTime.now())")
    })
    Story createStoryRequest2Story(StoryCreateRequest request);

    List<StoryResponse> storyPo2ResponseList(List<Story> list);

    StoryResponse storyPo2Response(Story story);

}
