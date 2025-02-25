package studio.lingye.story.manager;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import studio.lingye.story.converter.StoryAlbumConverter;
import studio.lingye.story.model.bo.ImageBo;
import studio.lingye.story.model.po.StoryAlbum;
import studio.lingye.story.model.po.StoryAlbumPhoto;
import studio.lingye.story.model.response.StoryAlbumPhotoResponse;
import studio.lingye.story.model.response.StoryAlbumResponse;
import studio.lingye.story.service.IStoryAlbumPhotoService;

import java.util.Collections;
import java.util.List;

@Service
public class StoryAlbumManager {

    @Autowired
    private IStoryAlbumPhotoService storyAlbumPhotoService;

    @Autowired
    private StoryAlbumConverter storyAlbumConverter;

    public IPage<StoryAlbumResponse> storyAlbum2SimplePage(IPage<StoryAlbum> pageList) {
        return pageList.convert(e -> {
            StoryAlbumResponse storyAlbumResponse = storyAlbumConverter.storyAlbum2Response(e);
            storyAlbumResponse.setPhotoList(Collections.emptyList());
            // 查询照片列表
            QueryWrapper<StoryAlbumPhoto> storyAlbumPhotoQueryWrapper = new QueryWrapper<>();
            storyAlbumPhotoQueryWrapper.lambda().eq(StoryAlbumPhoto::getSapSaId, e.getSaId());
            int count = storyAlbumPhotoService.count(storyAlbumPhotoQueryWrapper);
            storyAlbumResponse.setSaPhotoCount(count);
            return storyAlbumResponse;
        });
    }

    public StoryAlbumResponse storyAlbum2Detail(StoryAlbum storyAlbum) {
        StoryAlbumResponse storyAlbumResponse = storyAlbumConverter.storyAlbum2Response(storyAlbum);
        // 查询照片列表
        QueryWrapper<StoryAlbumPhoto> storyAlbumPhotoQueryWrapper = new QueryWrapper<>();
        storyAlbumPhotoQueryWrapper.lambda().eq(StoryAlbumPhoto::getSapSaId, storyAlbum.getSaId());
        List<StoryAlbumPhoto> photoList = storyAlbumPhotoService.list(storyAlbumPhotoQueryWrapper);
        List<ImageBo> imageBoList = storyAlbumConverter.storyAlbumPhoto2ImageBoList(photoList);
        // 返回
        storyAlbumResponse.setPhotoList(imageBoList);
        storyAlbumResponse.setSaPhotoCount(imageBoList.size());
        return storyAlbumResponse;

    }

}
