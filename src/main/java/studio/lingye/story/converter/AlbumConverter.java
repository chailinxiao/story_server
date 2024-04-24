package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Album;
import studio.lingye.story.model.request.PublishAlbumRequest;
import studio.lingye.story.model.response.AlbumResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface AlbumConverter {

    @Mappings({
            @Mapping(target = "albumId", source = "id"),
            @Mapping(target = "albumTitle", source = "title"),
            @Mapping(target = "albumImg", source = "img"),
            @Mapping(target = "albumUserId", source = "userId"),
            @Mapping(target = "albumStoryId", source = "storyId"),
            @Mapping(target = "albumCreateTime", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "albumUpdateTime", expression = "java(java.time.LocalDateTime.now())")
    })
    Album publishRequest2po(PublishAlbumRequest request);

    AlbumResponse album2Response(Album note);

    List<AlbumResponse> albumList2Response(List<Album> list);

}
