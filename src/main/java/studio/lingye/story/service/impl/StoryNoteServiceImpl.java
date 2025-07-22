package studio.lingye.story.service.impl;

import com.alibaba.fastjson2.JSON;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import studio.lingye.story.constant.enums.LikeTypeEnum;
import studio.lingye.story.converter.StoryNoteConverter;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.manager.StoryNoteManager;
import studio.lingye.story.model.bo.ImageBo;
import studio.lingye.story.model.po.Like;
import studio.lingye.story.model.po.StoryNote;
import studio.lingye.story.mapper.StoryNoteMapper;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.request.NoteInfoRequest;
import studio.lingye.story.model.request.StoryNoteRequest;
import studio.lingye.story.model.response.StoryNoteResponse;
import studio.lingye.story.service.ILikeService;
import studio.lingye.story.service.IStoryNoteService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 笔记信息表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
@Service
public class StoryNoteServiceImpl extends ServiceImpl<StoryNoteMapper, StoryNote> implements IStoryNoteService {

    @Autowired
    private ILikeService likeService;

    @Autowired
    private IStoryService storyService;

    @Autowired
    private StoryNoteConverter storyNoteConverter;

    @Autowired
    private StoryNoteManager storyNoteManager;

    @Override
    public ResponseResult<Void> publish(StoryNoteRequest.PublishRequest request) {
        Story story = storyService.getById(request.getStoryId());
        if (story == null) {
            throw new CodeMessageException(MessageCode.STORY_NOT_FOUND);
        }
        StoryNote note = storyNoteConverter.publishRequest2po(request);
        this.save(note);
        return ResponseResult.success();
    }

    @Override
    public ResponseResult<IPage<StoryNoteResponse>> pageMoreNote(StoryNoteRequest.QueryRequest request) {
        if (request.getLastId() == null) {
            request.setLastId(0L);
        }
        QueryWrapper<StoryNote> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(request.getStoryId() != null, StoryNote::getNoteStoryId, request.getStoryId());
        queryWrapper.lambda().eq(request.getVisibility() != null, StoryNote::getNoteVisibility, request.getVisibility());
        queryWrapper.lambda().orderByDesc(StoryNote::getNoteId);
        IPage<StoryNote> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()), queryWrapper);
        return ResponseResult.success(storyNoteManager.convert2NoteResponseList(page, request.getUserId()));
    }

    @Override
    public ResponseResult<StoryNoteResponse> detail(NoteInfoRequest request) {
        StoryNote note = this.getById(request.getNoteId());
        return ResponseResult.success(storyNoteManager.toNoteResponse(note, request.getUserId()));
    }

    @Override
    public boolean update(StoryNote storyNote) {
        storyNote.setNoteImg(processImageBo(storyNote.getNoteImg()));
        return this.updateById(storyNote);
    }

    @Override
    public boolean like(Long noteId, Long userId) {
        Like like = new Like();
        like.setLikeCreateTime(LocalDateTime.now());
        like.setLikeUpdateTime(LocalDateTime.now());
        like.setLikeUserId(userId);
        like.setLikeType(LikeTypeEnum.NOTE.getCode());
        like.setLikeTargetId(noteId);
        boolean save = likeService.save(like);
        if (save) {
            this.lambdaUpdate()
                    .setSql("note_like_count=note_like_count+1")
                    .eq(StoryNote::getNoteId, noteId)
                    .update();
        }
        return save;
    }

    @Override
    public boolean unlike(Long noteId, Long userId) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("like_user_id", userId);
        queryWrapper.eq("like_type", LikeTypeEnum.NOTE.getCode());
        queryWrapper.eq("like_target_id", noteId);
        boolean remove = likeService.remove(queryWrapper);
        if (remove) {
            this.lambdaUpdate()
                    .setSql("note_like_count=note_like_count-1")
                    .eq(StoryNote::getNoteId, noteId)
                    .update();
        }
        return remove;
    }

    private String processImageBo(String imgStr) {
        if (StringUtils.isBlank(imgStr)) {
            return null;
        }
        List<ImageBo> imageBoList = JSON.parseArray(imgStr, ImageBo.class);
        imageBoList.forEach(e -> {
            if (StringUtils.isBlank(e.getThumbnail())) {
                e.setThumbnail(e.getUrl() + "?/0/w/200/h/200");
            }
        });
        return JSON.toJSONString(imageBoList);
    }

}
