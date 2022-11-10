package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.request.PublishNoteRequest;
import studio.lingye.story.model.response.NoteResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NoteConverter {

    @Mappings({
            @Mapping(target = "noteId", source = "id"),
            @Mapping(target = "noteTitle", source = "title"),
            @Mapping(target = "noteImg", source = "img"),
            @Mapping(target = "noteContent", source = "content"),
            @Mapping(target = "noteUserId", source = "userId"),
            @Mapping(target = "noteStoryId", source = "storyId"),
            @Mapping(target = "noteVisibility", source = "visibility"),
            @Mapping(target = "noteCreateTime", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "noteUpdateTime", expression = "java(java.time.LocalDateTime.now())")
    })
    Note publishRequest2po(PublishNoteRequest request);

    NoteResponse note2Response(Note note);

    List<NoteResponse> noteList2Response(List<Note> list);

}
