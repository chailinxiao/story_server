package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.constant.enums.LikeTypeEnum;
import studio.lingye.story.constant.enums.NoteTopEnum;
import studio.lingye.story.constant.enums.NoteVisibilityEnum;
import studio.lingye.story.converter.NoteConverter;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.manager.NoteManager;
import studio.lingye.story.model.po.Like;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.request.*;
import studio.lingye.story.service.ILikeService;
import studio.lingye.story.service.INoteService;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 笔记信息表 前端控制器
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
@RestController
@RequestMapping("/api/note")
public class NoteController {
//
//    @Autowired
//    private INoteService noteService;
//
//    @Autowired
//    private ILikeService likeService;
//
//    @Autowired
//    private IStoryService storyService;
//
//    @Autowired
//    private NoteManager noteManager;
//
//    @Autowired
//    private NoteConverter noteConverter;
//
//    /**
//     * 加载广场笔记置顶
//     * @param request
//     * @return
//     */
//    @PostMapping("pageTopPublic")
//    public ResponseResult pageTopPublic(PageMorePublicNoteRequest request) {
//        if (request.getLastId() == null) {
//            request.setLastId(0L);
//        }
//        QueryWrapper queryWrapper = new QueryWrapper();
//        queryWrapper.eq("note_visibility", NoteVisibilityEnum.PUBLIC.getCode());
//        queryWrapper.eq("note_top", NoteTopEnum.PUBLIC.getCode());
//        queryWrapper.lt(request.getLastId() > 0, "note_id", request.getLastId());
//        queryWrapper.orderByDesc("note_id");
//        queryWrapper.last("limit " + request.getPageSize());
//        List list = noteService.list(queryWrapper);
//        return ResponseResult.success(noteManager.toNoteResponseList(list, request.getUserId()));
//    }
//
//    /**
//     * 加载广场笔记
//     * @param request
//     * @return
//     */
//    @PostMapping("pageMorePublic")
//    public ResponseResult pageMorePublic(PageMorePublicNoteRequest request) {
//        if (request.getLastId() == null) {
//            request.setLastId(0L);
//        }
//        QueryWrapper queryWrapper = new QueryWrapper();
//        queryWrapper.eq("note_visibility", NoteVisibilityEnum.PUBLIC.getCode());
//        queryWrapper.ne("note_top", NoteTopEnum.PUBLIC.getCode());
//        queryWrapper.lt(request.getLastId() > 0, "note_id", request.getLastId());
//        queryWrapper.orderByDesc("note_id");
//        queryWrapper.last("limit " + request.getPageSize());
//        List list = noteService.list(queryWrapper);
//        return ResponseResult.success(noteManager.toNoteResponseList(list, request.getUserId()));
//    }
//
//    /**
//     * 加载目标用户的笔记
//     * @param request
//     * @return
//     */
//    @PostMapping("pageMoreTarget")
//    public ResponseResult pageMoreTarget(PageMoreTargetNoteRequest request) {
//        if (request.getLastId() == null) {
//            request.setLastId(0L);
//        }
//        QueryWrapper queryWrapper = new QueryWrapper();
//        queryWrapper.eq(request.getTargetId() != null, "note_user_id", request.getTargetId());
//        queryWrapper.eq("note_story_id", 0L);
//        queryWrapper.lt(request.getLastId() > 0, "note_id", request.getLastId());
//        queryWrapper.orderByDesc("note_id");
//        queryWrapper.last("limit " + request.getPageSize());
//        List list = noteService.list(queryWrapper);
//        return ResponseResult.success(noteManager.toNoteResponseList(list, request.getUserId()));
//    }
//
//    /**
//     * 加载故事内的笔记
//     * @param request
//     * @return
//     */
//    @PostMapping("pageMoreStory")
//    public ResponseResult pageMoreStory(PageMoreStoryNoteRequest request) {
//        if (request.getLastId() == null) {
//            request.setLastId(0L);
//        }
//        QueryWrapper queryWrapper = new QueryWrapper();
//        queryWrapper.eq("note_story_id", request.getStoryId());
//        queryWrapper.lt(request.getLastId() > 0, "note_id", request.getLastId());
//        queryWrapper.orderByDesc("note_id");
//        queryWrapper.last("limit " + request.getPageSize());
//        List list = noteService.list(queryWrapper);
//        return ResponseResult.success(noteManager.toNoteResponseList(list, request.getUserId()));
//    }
//
//    /**
//     * 加载点赞过的笔记
//     * @param request
//     * @return
//     */
//    @PostMapping("pageMoreLike")
//    public ResponseResult pageMoreLike(PageMoreLikeNoteRequest request) {
//        if (request.getLastId() == null) {
//            request.setLastId(0L);
//        }
//        IPage<Like> page = new Page<>(request.getPageNum(), request.getPageSize());
//        QueryWrapper queryWrapper = new QueryWrapper();
//        queryWrapper.eq("like_user_id", request.getUserId());
//        queryWrapper.eq("like_type", LikeTypeEnum.NOTE.getCode());
//        queryWrapper.orderByDesc("like_create_time");
//        IPage<Like> pageList = likeService.page(page, queryWrapper);
//        List<Note> list = new ArrayList<>();
//        List<Like> records = pageList.getRecords();
//        if (!CollectionUtils.isEmpty(records)) {
//            List<Long> noteIdList = new ArrayList<>();
//            records.forEach(e -> {
//                noteIdList.add(e.getLikeTargetId());
//            });
//            list = noteService.lambdaQuery().in(Note::getNoteId, noteIdList).list();
//        }
//        return ResponseResult.success(noteManager.toNoteResponseList(list, request.getUserId()));
//    }
//
//    /**
//     * 发布笔记
//     * @param request
//     * @return
//     */
//    @PostMapping("publish")
//    public ResponseResult publish(PublishNoteRequest request) {
//        Story story = null;
//        if (request.getStoryId() != null) {
//            story = storyService.getById(request.getStoryId());
//            if (Objects.equals(story.getStoryReadonly(), 1)) {
//                throw new CodeMessageException(MessageCode.THIRD_SMS_ERROR);
//            }
//        }
//        if (request.getShowToSquare() == null) {
//            request.setShowToSquare(0);
//        }
//        Note note = noteConverter.publishRequest2po(request);
//        if (request.getShowToSquare() == 1) {
//            note.setNoteVisibility(NoteVisibilityEnum.PUBLIC.getCode());
//        } else if (request.getStoryId() != null) {
//            note.setNoteVisibility(NoteVisibilityEnum.STORY.getCode());
//        } else {
//            note.setNoteVisibility(NoteVisibilityEnum.SELF.getCode());
//        }
//        noteService.publish(note, story);
//        return ResponseResult.success();
//    }
//
//    @PostMapping("update")
//    public ResponseResult update(UpdateNoteRequest request) {
//        Note note = noteService.getById(request.getId());
//        if (note == null) {
//            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
//        }
//        Note forUpdate = new Note();
//        forUpdate.setNoteId(request.getId());
//        forUpdate.setNoteUpdateTime(LocalDateTime.now());
//        if (StringUtils.isNotBlank(request.getTitle())) {
//            forUpdate.setNoteTitle(request.getTitle());
//        }
//        if (StringUtils.isNotBlank(request.getContent())) {
//            forUpdate.setNoteContent(request.getContent());
//        }
//        if (StringUtils.isNotBlank(request.getImg())) {
//            forUpdate.setNoteImg(request.getImg());
//        }
//        boolean update = noteService.update(forUpdate);
//        if (!update) {
//            return ResponseResult.error(MessageCode.SERVICE_ERROR);
//        }
//        return ResponseResult.success();
//    }
//
//    /**
//     * 笔记详情
//     * @param request
//     * @return
//     */
//    @PostMapping("view")
//    public ResponseResult view(NoteInfoRequest request) {
//        Note note = noteService.lambdaQuery()
//                .eq(Note::getNoteId, request.getNoteId())
//                .one();
//        noteService.lambdaUpdate()
//                .setSql("note_view_count=note_view_count+1")
//                .eq(Note::getNoteId, request.getNoteId())
//                .update();
//        return ResponseResult.success(noteManager.toNoteResponse(note, request.getUserId()));
//
//    }
//
//    /**
//     * 点赞
//     * @param request
//     * @return
//     */
//    @PostMapping("like")
//    public ResponseResult like(LikeNoteRequest request) {
//        Note note = noteService.getById(request.getNoteId());
//        if (note == null) {
//            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
//        }
//        noteService.like(request.getNoteId(), request.getUserId());
//        return ResponseResult.success();
//    }
//
//    /**
//     * 取消点赞
//     * @param request
//     * @return
//     */
//    @PostMapping("unlike")
//    public ResponseResult unlike(LikeNoteRequest request) {
//        Note note = noteService.getById(request.getNoteId());
//        if (note == null) {
//            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
//        }
//        noteService.unlike(request.getNoteId(), request.getUserId());
//        return ResponseResult.success();
//    }
//
//    /**
//     * 删除笔记
//     * @param request
//     * @return
//     */
//    @PostMapping("remove")
//    public ResponseResult remove(RemoveNoteRequest request) {
//        Note note = noteService.getById(request.getNoteId());
//        if (note == null) {
//            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
//        }
//        noteService.removeById(request.getNoteId());
//        return ResponseResult.success();
//    }

}
