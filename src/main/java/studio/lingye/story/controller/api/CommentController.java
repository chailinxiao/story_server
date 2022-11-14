package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.constant.enums.CommentTypeEnum;
import studio.lingye.story.manager.CommentManager;
import studio.lingye.story.model.po.Comment;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.request.CommentNoteRequest;
import studio.lingye.story.model.request.PageMoreCommentRequest;
import studio.lingye.story.model.request.PageMoreReplyRequest;
import studio.lingye.story.model.request.ReplyCommentRequest;
import studio.lingye.story.service.ICommentService;
import studio.lingye.story.service.INoteService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("api/comment")
public class CommentController {

    @Autowired
    private ICommentService commentService;

    @Autowired
    private INoteService noteService;

    @Autowired
    private CommentManager commentManager;

    /**
     * 加载更多评论
     * @param request
     * @return
     */
    @PostMapping("pageMoreComment")
    public ResponseResult pageMoreComment(PageMoreCommentRequest request) {
        if (request.getLastId() == null) {
            request.setLastId(0L);
        }
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("comment_type", CommentTypeEnum.NOTE.getCode());
        queryWrapper.eq("comment_note_id", request.getNoteId());
        if (request.getLastId() > 0) {
            queryWrapper.lt("comment_id", request.getLastId());
        }
        queryWrapper.orderByDesc("comment_id");
        queryWrapper.last("limit " + request.getPageSize());
        List list = commentService.list(queryWrapper);
        return ResponseResult.success(commentManager.toCommentResponse(list));
    }

    /**
     * 加载更多回复
     * @param request
     * @return
     */
    @PostMapping("pageMoreReply")
    public ResponseResult pageMoreReply(PageMoreReplyRequest request) {
        if (request.getLastId() == null) {
            request.setLastId(0L);
        }
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("comment_type", CommentTypeEnum.COMMENT.getCode());
        queryWrapper.eq("comment_note_id", request.getNoteId());
        queryWrapper.eq("comment_target_id", request.getCommentId());
        if (request.getLastId() > 0) {
            queryWrapper.lt("comment_id", request.getLastId());
        }
        queryWrapper.orderByDesc("comment_id");
        queryWrapper.last("limit " + request.getPageSize());
        List list = commentService.list(queryWrapper);
        return ResponseResult.success(commentManager.toReplyResponse(list));
    }

    /**
     * 评论笔记
     * @param request
     * @return
     */
    @PostMapping("commentNote")
    public ResponseResult commentNote(CommentNoteRequest request) {
        Note note = noteService.getById(request.getNoteId());
        if (note == null) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        Comment comment = new Comment();
        comment.setCommentContent(request.getContent());
        comment.setCommentCreateTime(LocalDateTime.now());
        comment.setCommentUpdateTime(LocalDateTime.now());
        comment.setCommentUserId(request.getUserId());
        comment.setCommentNoteId(note.getNoteId());
        comment.setCommentType(CommentTypeEnum.NOTE.getCode());
        commentService.save(comment);
        return ResponseResult.success();
    }

    /**
     * 回复评论
     * @return
     */
    @PostMapping("replyComment")
    public ResponseResult replyComment(ReplyCommentRequest request) {
        Note note = noteService.getById(request.getNoteId());
        if (note == null) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        Comment comment = commentService.getById(request.getCommentId());
        if (comment == null) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        Comment reply = new Comment();
        reply.setCommentCreateTime(LocalDateTime.now());
        reply.setCommentUpdateTime(LocalDateTime.now());
        reply.setCommentUserId(request.getUserId());
        reply.setCommentNoteId(note.getNoteId());
        reply.setCommentContent(request.getContent());
        reply.setCommentType(CommentTypeEnum.COMMENT.getCode());
        reply.setCommentTargetId(comment.getCommentId());
        reply.setCommentTargetUserId(comment.getCommentUserId());
        commentService.save(reply);
        return ResponseResult.success();
    }

}
