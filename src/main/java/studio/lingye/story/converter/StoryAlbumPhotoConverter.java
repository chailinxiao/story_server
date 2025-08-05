package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.StoryAlbumPhoto;
import studio.lingye.story.model.request.StoryAlbumPhotoRequest;
import studio.lingye.story.model.response.StoryAlbumPhotoResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StoryAlbumPhotoConverter {

    StoryAlbumPhotoResponse.DetailResponse entity2DetailResponse(StoryAlbumPhoto storyAlbumPhoto);
    List<StoryAlbumPhotoResponse.DetailResponse> entity2DetailResponseList(List<StoryAlbumPhoto> list);

    StoryAlbumPhoto saveRequest2Entity(StoryAlbumPhotoRequest.SaveRequest saveRequest);

}
