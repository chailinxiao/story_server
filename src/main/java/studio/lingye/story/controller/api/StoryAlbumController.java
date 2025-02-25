package studio.lingye.story.controller.api;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.converter.StoryAlbumConverter;
import studio.lingye.story.manager.StoryAlbumManager;
import studio.lingye.story.model.bo.ImageBo;
import studio.lingye.story.model.po.StoryAlbum;
import studio.lingye.story.model.po.StoryAlbumPhoto;
import studio.lingye.story.model.request.*;
import studio.lingye.story.model.request.base.BaseStoryAlbumPhotoRequest;
import studio.lingye.story.model.request.base.BaseStoryAlbumRequest;
import studio.lingye.story.model.response.StoryAlbumResponse;
import studio.lingye.story.service.IStoryAlbumPhotoService;
import studio.lingye.story.service.IStoryAlbumService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/story/album")
public class StoryAlbumController {

    @Autowired
    private IStoryAlbumService storyAlbumService;

    @Autowired
    private IStoryAlbumPhotoService storyAlbumPhotoService;

    @Autowired
    private StoryAlbumManager storyAlbumManager;

    @Autowired
    private StoryAlbumConverter storyAlbumConverter;

    /**
     * 加载故事内的相册
     */
    @PostMapping("pageAlbum")
    public ResponseResult<IPage<StoryAlbumResponse>> pageAlbum(PageStoryAlbumRequest request) {
        if (request.getLastId() == null) {
            request.setLastId(0L);
        }
        Page<StoryAlbum> page = new Page<>(request.getPageNum(), request.getPageSize());
        QueryWrapper<StoryAlbum> storyAlbumQueryWrapper = new QueryWrapper<>();
        storyAlbumQueryWrapper.lambda().eq(StoryAlbum::getSaStoryId, request.getStoryId());
        storyAlbumQueryWrapper.lambda().orderByDesc(StoryAlbum::getSaCreateTime);

        IPage<StoryAlbum> pageList = storyAlbumService.page(page, storyAlbumQueryWrapper);
        return ResponseResult.success(storyAlbumManager.storyAlbum2SimplePage(pageList));
    }

    /**
     * 相册详情
     */
    @PostMapping("detail")
    public ResponseResult<StoryAlbumResponse> detail(BaseStoryAlbumRequest request) {
        StoryAlbum storyAlbum = storyAlbumService.getById(request.getSaId());
        return ResponseResult.success(storyAlbumManager.storyAlbum2Detail(storyAlbum));
    }

    /**
     * 发布相册
     */
    @PostMapping("publish")
    public ResponseResult<Void> publish(PublishStoryAlbumRequest request) {
        List<ImageBo> imageBoList = JSON.parseArray(request.getImg(), ImageBo.class);
        if (CollectionUtils.isEmpty(imageBoList)) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        StoryAlbum storyAlbum = storyAlbumConverter.publishRequest2po(request);
        storyAlbum.setSaCover(imageBoList.get(0).getUrl());
        storyAlbumService.save(storyAlbum);
        List<StoryAlbumPhoto> storyAlbumPhotoList = new ArrayList<>();
        for (ImageBo imageBo : imageBoList) {
            StoryAlbumPhoto sap = storyAlbumConverter.imageBo2StoryAlbumPhoto(imageBo);
            sap.setSapStoryId(request.getStoryId());
            sap.setSapSaId(storyAlbum.getSaId());
            sap.setSapCreateTime(LocalDateTime.now());
            sap.setSapUpdateTime(LocalDateTime.now());
            storyAlbumPhotoList.add(sap);
        }
        storyAlbumPhotoService.saveBatch(storyAlbumPhotoList);
        return ResponseResult.success();
    }

    /**
     * 更新相册
     */
    @PostMapping("update")
    public ResponseResult<Void> update(UpdateStoryAlbumRequest request) {
        StoryAlbum storyAlbum = storyAlbumService.getById(request.getId());
        if (storyAlbum == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        StoryAlbum forUpdate = new StoryAlbum();
        forUpdate.setSaId(request.getId());
        forUpdate.setSaUpdateTime(LocalDateTime.now());
        if (StringUtils.isNotBlank(request.getTitle())) {
            forUpdate.setSaTitle(request.getTitle());
        }
        boolean update = storyAlbumService.updateById(forUpdate);
        if (!update) {
            return ResponseResult.error(MessageCode.SERVICE_ERROR);
        }
        return ResponseResult.success();
    }

    /**
     * 删除相册
     */
    @PostMapping("remove")
    public ResponseResult<Void> remove(BaseStoryAlbumRequest request) {
        StoryAlbum storyAlbum = storyAlbumService.getById(request.getSaId());
        if (storyAlbum == null) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        storyAlbumService.removeById(request.getSaId());
        return ResponseResult.success();
    }

    /**
     * 设置为封面
     */
    @PostMapping("setCover")
    public ResponseResult<StoryAlbumResponse> setCover(BaseStoryAlbumPhotoRequest request) {
        StoryAlbumPhoto storyAlbumPhoto = storyAlbumPhotoService.getById(request.getSapId());

        StoryAlbum forUpdate = new StoryAlbum();
        forUpdate.setSaId(request.getSaId());
        forUpdate.setSaCover(storyAlbumPhoto.getSapUrl());
        forUpdate.setSaUpdateTime(LocalDateTime.now());
        boolean update = storyAlbumService.updateById(forUpdate);
        if (!update) {
            return ResponseResult.error(MessageCode.SERVICE_ERROR);
        }

        StoryAlbum storyAlbum = storyAlbumService.getById(request.getSaId());
        return ResponseResult.success(storyAlbumManager.storyAlbum2Detail(storyAlbum));
    }

    /**
     * 删除照片
     */
    @PostMapping("removePhoto")
    public ResponseResult<StoryAlbumResponse> removePhoto(BaseStoryAlbumPhotoRequest request) {
        storyAlbumPhotoService.removeById(request.getSapId());
        StoryAlbum storyAlbum = storyAlbumService.getById(request.getSaId());
        return ResponseResult.success(storyAlbumManager.storyAlbum2Detail(storyAlbum));
    }

    @PostMapping("appendPhoto")
    public ResponseResult<StoryAlbumResponse> appendPhoto(AppendPhotoRequest request) {
        StoryAlbum storyAlbum = storyAlbumService.getById(request.getSaId());

        List<ImageBo> imageBoList = JSON.parseArray(request.getImg(), ImageBo.class);
        if (CollectionUtils.isEmpty(imageBoList)) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        List<StoryAlbumPhoto> storyAlbumPhotoList = new ArrayList<>();
        for (ImageBo imageBo : imageBoList) {
            StoryAlbumPhoto sap = storyAlbumConverter.imageBo2StoryAlbumPhoto(imageBo);
            sap.setSapStoryId(storyAlbum.getSaStoryId());
            sap.setSapSaId(storyAlbum.getSaId());
            sap.setSapCreateTime(LocalDateTime.now());
            sap.setSapUpdateTime(LocalDateTime.now());
            storyAlbumPhotoList.add(sap);
        }
        storyAlbumPhotoService.saveBatch(storyAlbumPhotoList);

        storyAlbum = storyAlbumService.getById(request.getSaId());
        return ResponseResult.success(storyAlbumManager.storyAlbum2Detail(storyAlbum));
    }

}
