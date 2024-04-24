package studio.lingye.story.controller.api;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.converter.AlbumConverter;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.manager.AlbumManager;
import studio.lingye.story.model.po.Album;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.request.*;
import studio.lingye.story.model.response.AlbumResponse;
import studio.lingye.story.service.IAlbumService;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 相册信息表 前端控制器
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
@RestController
@RequestMapping("/api/album")
public class AlbumController {

    @Autowired
    private IAlbumService albumService;

    @Autowired
    private IStoryService storyService;

    @Autowired
    private AlbumManager albumManager;

    @Autowired
    private AlbumConverter albumConverter;

    /**
     * 加载故事内的相册
     */
    @PostMapping("pageMoreStory")
    public ResponseResult<List<AlbumResponse>> pageMoreStory(PageMoreStoryAlbumRequest request) {
        if (request.getLastId() == null) {
            request.setLastId(0L);
        }
        List<Album> albumList = albumService.lambdaQuery()
                .eq(Album::getAlbumStoryId, request.getStoryId())
                .lt(request.getLastId() > 0, Album::getAlbumId, request.getLastId())
                .orderByDesc(Album::getAlbumCreateTime)
                .last("limit " + request.getPageSize())
                .list();
        return ResponseResult.success(albumManager.toAlbumResponseList(albumList, request.getUserId()));
    }

    /**
     * 相册详情
     */
    @PostMapping("detail")
    public ResponseResult<AlbumResponse> detail(Long id) {
        Album album = albumService.lambdaQuery()
                .eq(Album::getAlbumId, id)
                .one();
        return ResponseResult.success(albumManager.toAlbumResponse(album, album.getAlbumUserId()));
    }

    /**
     * 发布相册
     */
    @PostMapping("publish")
    public ResponseResult<Void> publish(PublishAlbumRequest request) {
        Story story = null;
        if (request.getStoryId() != null) {
            story = storyService.getById(request.getStoryId());
            if (Objects.equals(story.getStoryReadonly(), 1)) {
                throw new CodeMessageException(MessageCode.THIRD_SMS_ERROR);
            }
        }
        Album album = albumConverter.publishRequest2po(request);
        albumService.publish(album, story);
        return ResponseResult.success();
    }

    /**
     * 更新相册
     */
    @PostMapping("update")
    public ResponseResult<Void> update(UpdateAlbumRequest request) {
        Album album = albumService.getById(request.getId());
        if (album == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        Album forUpdate = new Album();
        forUpdate.setAlbumId(request.getId());
        forUpdate.setAlbumUpdateTime(LocalDateTime.now());
        if (StringUtils.isNotBlank(request.getTitle())) {
            forUpdate.setAlbumTitle(request.getTitle());
        }
        if (StringUtils.isNotBlank(request.getImg())) {
            forUpdate.setAlbumImg(request.getImg());
        }
        boolean update = albumService.update(forUpdate);
        if (!update) {
            return ResponseResult.error(MessageCode.SERVICE_ERROR);
        }
        return ResponseResult.success();
    }

    /**
     * 删除相册
     */
    @PostMapping("remove")
    public ResponseResult<Void> remove(RemoveAlbumRequest request) {
        Album album = albumService.getById(request.getAlbumId());
        if (album == null) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        albumService.removeById(request.getAlbumId());
        return ResponseResult.success();
    }

}
