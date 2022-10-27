package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.request.PublishNoteRequest;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface NoteConverter {

    @Mappings({
            @Mapping(target = "noteId", source = "id"),
            @Mapping(target = "noteContent", source = "content"),
            @Mapping(target = "noteUserId", source = "userId"),
            @Mapping(target = "noteCreateTime", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "noteUpdateTime", expression = "java(java.time.LocalDateTime.now())")
    })
    Note publishRequest2po(PublishNoteRequest request);

}
