package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.StoryNote;
import studio.lingye.story.model.request.StoryNoteRequest;
import studio.lingye.story.model.response.StoryNoteResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StoryNoteConverter {

    @Mappings({
            @Mapping(target = "noteId", source = "id"),
            @Mapping(target = "noteTitle", source = "title"),
            @Mapping(target = "noteContent", source = "content"),
            @Mapping(target = "noteUserId", source = "userId"),
            @Mapping(target = "noteStoryId", source = "storyId"),
            @Mapping(target = "noteVisibility", source = "visibility"),
            @Mapping(target = "noteCreateTime", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "noteUpdateTime", expression = "java(java.time.LocalDateTime.now())")
    })
    StoryNote publishRequest2po(StoryNoteRequest.PublishRequest request);

    StoryNoteResponse note2Response(StoryNote storyNote);

    List<StoryNoteResponse> noteList2Response(List<StoryNote> list);

}
