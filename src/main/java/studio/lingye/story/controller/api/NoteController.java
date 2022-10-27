package studio.lingye.story.controller.api;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.converter.NoteConverter;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.request.PageMoreNoteRequest;
import studio.lingye.story.model.request.RefreshMoreNoteRequest;
import studio.lingye.story.model.request.RemoveNoteRequest;
import studio.lingye.story.model.request.PublishNoteRequest;
import studio.lingye.story.service.INoteService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.util.List;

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
    private NoteConverter noteConverter;

    /**
     * 下拉刷新数据
     * @param request
     * @return
     */
    @PostMapping("refreshMore")
    public ResponseResult refreshMore(RefreshMoreNoteRequest request) {
        List<Note> list = noteService.lambdaQuery()
                .eq(Note::getNoteUserId, request.getUserId())
                .gt(Note::getNoteId, request.getFirstId())
                .orderByDesc(Note::getNoteId)
                .list();
        return ResponseResult.success(list);
    }

    /**
     * 上拉加载数据
     * @param request
     * @return
     */
    @PostMapping("pageMore")
    public ResponseResult pageMore(PageMoreNoteRequest request) {
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("note_user_id", request.getUserId());
        if (request.getLastId() > 0) {
            queryWrapper.lt("note_id", request.getLastId());
        }
        queryWrapper.orderByDesc("note_id");
        queryWrapper.last("limit " + request.getPageSize());
        List list = noteService.list(queryWrapper);
        return ResponseResult.success(list);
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

}
