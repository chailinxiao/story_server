package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.bo.ImageBo;
import studio.lingye.story.model.po.StoryAlbum;
import studio.lingye.story.model.po.StoryAlbumPhoto;
import studio.lingye.story.model.request.PublishStoryAlbumRequest;
import studio.lingye.story.model.response.StoryAlbumPhotoResponse;
import studio.lingye.story.model.response.StoryAlbumResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StoryAlbumConverter {

    @Mappings({
            @Mapping(target = "saTitle", source = "title"),
            @Mapping(target = "saStoryId", source = "storyId"),
            @Mapping(target = "saCreateTime", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "saUpdateTime", expression = "java(java.time.LocalDateTime.now())")
    })
    StoryAlbum publishRequest2po(PublishStoryAlbumRequest request);

    StoryAlbumResponse storyAlbum2Response(StoryAlbum storyAlbum);

    List<StoryAlbumResponse> storyAlbum2ResponseList(List<StoryAlbum> list);




    @Mappings({
            @Mapping(target = "id", source = "sapId"),
            @Mapping(target = "url", source = "sapUrl"),
            @Mapping(target = "thumbnail", source = "sapThumbnail"),
            @Mapping(target = "width", source = "sapWidth"),
            @Mapping(target = "height", source = "sapHeight"),
            @Mapping(target = "size", source = "sapSize"),
    })
    ImageBo storyAlbumPhoto2ImageBo(StoryAlbumPhoto storyAlbumPhoto);

    List<ImageBo> storyAlbumPhoto2ImageBoList(List<StoryAlbumPhoto> list);

    @Mappings({
            @Mapping(target = "sapUrl", source = "url"),
            @Mapping(target = "sapThumbnail", source = "thumbnail"),
            @Mapping(target = "sapWidth", source = "width"),
            @Mapping(target = "sapHeight", source = "height"),
            @Mapping(target = "sapSize", source = "size"),
            @Mapping(target = "sapCreateTime", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "sapUpdateTime", expression = "java(java.time.LocalDateTime.now())")
    })
    StoryAlbumPhoto imageBo2StoryAlbumPhoto(ImageBo storyAlbumPhoto);

    List<StoryAlbumPhoto> imageBo2StoryAlbumPhotoList(List<ImageBo> list);

}
