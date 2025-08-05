package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.bo.ImageBo;
import studio.lingye.story.model.po.StoryAlbum;
import studio.lingye.story.model.po.StoryAlbumPhoto;
import studio.lingye.story.model.request.StoryAlbumPhotoRequest;
import studio.lingye.story.model.request.StoryAlbumRequest;
import studio.lingye.story.model.response.StoryAlbumResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StoryAlbumConverter {

    StoryAlbumResponse.DetailResponse entity2DetailResponse(StoryAlbum storyAlbum);
    List<StoryAlbumResponse.DetailResponse> entity2DetailResponseList(List<StoryAlbum> list);

    StoryAlbum saveRequest2Entity(StoryAlbumRequest.SaveRequest saveRequest);

}
