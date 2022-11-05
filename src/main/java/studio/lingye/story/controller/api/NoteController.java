package studio.lingye.story.controller.api;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.constant.enums.LikeTypeEnum;
import studio.lingye.story.converter.NoteConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.model.po.Collection;
import studio.lingye.story.model.po.Like;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.*;
import studio.lingye.story.model.response.NoteResponse;
import studio.lingye.story.service.ILikeService;
import studio.lingye.story.service.INoteService;
import studio.lingye.story.service.IUserService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

    @Autowired
    private INoteService noteService;

    @Autowired
    private IUserService userService;

    @Autowired
    private ILikeService likeService;

    @Autowired
    private NoteConverter noteConverter;

    @Autowired
    private UserConverter userConverter;

    /**
     * 下拉刷新数据
     * @param request
     * @return
     */
    @PostMapping("refreshMore")
    public ResponseResult refreshMore(RefreshMoreNoteRequest request) {
        List<Note> list = noteService.lambdaQuery()
                .eq(request.getTargetId() != null, Note::getNoteUserId, request.getTargetId())
                .gt(Note::getNoteId, request.getFirstId())
                .orderByDesc(Note::getNoteId)
                .list();
        return ResponseResult.success(toResponse(list));
    }

    /**
     * 上拉加载数据
     * @param request
     * @return
     */
    @PostMapping("pageMore")
    public ResponseResult pageMore(PageMoreNoteRequest request) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq(request.getTargetId() != null, "note_user_id", request.getTargetId());
        if (request.getLastId() > 0) {
            queryWrapper.lt("note_id", request.getLastId());
        }
        queryWrapper.orderByDesc("note_id");
        queryWrapper.last("limit " + request.getPageSize());
        List list = noteService.list(queryWrapper);
        return ResponseResult.success(toResponse(list));
    }

    /**
     * 发布笔记
     * @param request
     * @return
     */
    @PostMapping("publish")
    public ResponseResult publish(PublishNoteRequest request) {
        Note note = noteConverter.publishRequest2po(request);
        noteService.saveOrUpdate(note);
        return ResponseResult.success();
    }

    /**
     * 查看笔记
     * @param request
     * @return
     */
    @PostMapping("view")
    public ResponseResult view(LikeNoteRequest request) {
        Note note = noteService.getById(request.getNoteId());
        if (note == null) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        return ResponseResult.success();
    }

    /**
     * 点赞
     * @param request
     * @return
     */
    @PostMapping("like")
    public ResponseResult like(LikeNoteRequest request) {
        Note note = noteService.getById(request.getNoteId());
        if (note == null) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        Like like = new Like();
        like.setLikeCreateTime(LocalDateTime.now());
        like.setLikeUpdateTime(LocalDateTime.now());
        like.setLikeUserId(request.getUserId());
        like.setLikeType(LikeTypeEnum.NOTE.getCode());
        like.setLikeTargetId(note.getNoteId());
        like.setLikeTargetUserId(note.getNoteUserId());
        likeService.save(like);
        return ResponseResult.success();
    }

    /**
     * 取消点赞
     * @param request
     * @return
     */
    @PostMapping("unlike")
    public ResponseResult unlike(LikeNoteRequest request) {
        Note note = noteService.getById(request.getNoteId());
        if (note == null) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }

        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("like_user_id", request.getUserId());
        queryWrapper.eq("like_type", LikeTypeEnum.NOTE.getCode());
        queryWrapper.eq("like_target_id", note.getNoteId());
        likeService.remove(queryWrapper);
        return ResponseResult.success();
    }

    /**
     * 删除笔记
     * @param request
     * @return
     */
    @PostMapping("remove")
    public ResponseResult remove(RemoveNoteRequest request) {
        Note note = noteService.getById(request.getNoteId());
        if (note == null) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        noteService.removeById(request.getNoteId());
        return ResponseResult.success();
    }

    private List<NoteResponse> toResponse(List<Note> list) {
        List<NoteResponse> retList = new ArrayList<>();
        List<Long> userIdList = new ArrayList<>();
        list.forEach(e -> {
            userIdList.add(e.getNoteUserId());
        });
        if (userIdList.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        List<User> userList = userService.lambdaQuery().in(User::getUserId, userIdList).list();
        Map<Long, User> collect = userList.stream().collect(Collectors.toMap(User::getUserId, e -> e));
        list.forEach(e -> {
            NoteResponse noteResponse = noteConverter.note2Response(e);
            if (collect.containsKey(e.getNoteUserId())) {
                User user = collect.get(e.getNoteUserId());
                noteResponse.setUserInfo(userConverter.userPo2Response(user));
            }
            retList.add(noteResponse);
        });
        return retList;
    }

}
