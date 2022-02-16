package studio.lingye.story.controller.api;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.annotation.SkipToken;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.NoteListRequest;
import studio.lingye.story.model.request.RemoveNoteRequest;
import studio.lingye.story.model.request.SaveNoteRequest;
import studio.lingye.story.model.request.SetPasswordRequest;
import studio.lingye.story.service.INoteService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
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

    @PostMapping("list")
    public ResponseResult list(NoteListRequest request) {
        List<Note> list = noteService.lambdaQuery()
                .eq(Note::getNoteUserId, request.getUserId())
                .list();
        return ResponseResult.success(list);
    }

    @PostMapping("save")
    public ResponseResult save(SaveNoteRequest request) {
        Note note = new Note();
        note.setNoteUserId(request.getUserId());
        note.setNoteContent(request.getContent());
        note.setNoteCreateTime(LocalDateTime.now());
        note.setNoteUpdateTime(LocalDateTime.now());
        noteService.save(note);
        return ResponseResult.success();
    }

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
