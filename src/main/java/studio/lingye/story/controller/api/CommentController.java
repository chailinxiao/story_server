package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.constant.enums.CommentTypeEnum;
import studio.lingye.story.converter.CommentConverter;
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

import java.util.List;

@RestController
@RequestMapping("api/comment")
public class CommentController {
//
//    @Autowired
//    private ICommentService commentService;
//
//    @Autowired
//    private INoteService noteService;
//
//    @Autowired
//    private CommentManager commentManager;
//
//    @Autowired
//    private CommentConverter commentConverter;
//
//    /**
//     * 加载更多评论
//     * @param request
//     * @return
//     */
//    @PostMapping("pageMoreComment")
//    public ResponseResult pageMoreComment(PageMoreCommentRequest request) {
//        if (request.getLastId() == null) {
//            request.setLastId(0L);
//        }
//        QueryWrapper queryWrapper = new QueryWrapper();
//        queryWrapper.eq("comment_type", CommentTypeEnum.NOTE.getCode());
//        queryWrapper.eq("comment_note_id", request.getNoteId());
//        if (request.getLastId() > 0) {
//            queryWrapper.lt("comment_id", request.getLastId());
//        }
//        queryWrapper.orderByDesc("comment_id");
//        queryWrapper.last("limit " + request.getPageSize());
//        List list = commentService.list(queryWrapper);
//        return ResponseResult.success(commentManager.toCommentResponse(list));
//    }
//
//    /**
//     * 加载更多回复
//     * @param request
//     * @return
//     */
//    @PostMapping("pageMoreReply")
//    public ResponseResult pageMoreReply(PageMoreReplyRequest request) {
//        if (request.getLastId() == null) {
//            request.setLastId(0L);
//        }
//        QueryWrapper queryWrapper = new QueryWrapper();
//        queryWrapper.eq("comment_type", CommentTypeEnum.COMMENT.getCode());
//        queryWrapper.eq("comment_note_id", request.getNoteId());
//        queryWrapper.eq("comment_target_id", request.getCommentId());
//        if (request.getLastId() > 0) {
//            queryWrapper.lt("comment_id", request.getLastId());
//        }
//        queryWrapper.orderByDesc("comment_id");
//        queryWrapper.last("limit " + request.getPageSize());
//        List list = commentService.list(queryWrapper);
//        return ResponseResult.success(commentManager.toReplyResponse(list));
//    }
//
//    /**
//     * 评论笔记
//     * @param request
//     * @return
//     */
//    @PostMapping("commentNote")
//    public ResponseResult commentNote(CommentNoteRequest request) {
//        Note note = noteService.getById(request.getNoteId());
//        if (note == null) {
//            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
//        }
//        Comment comment = commentConverter.commentNoteRequest2Comment(request);
//        commentService.commentNote(comment);
//        return ResponseResult.success(commentManager.toCommentResponse(comment));
//    }
//
//    /**
//     * 回复评论
//     * @return
//     */
//    @PostMapping("replyComment")
//    public ResponseResult replyComment(ReplyCommentRequest request) {
//        Note note = noteService.getById(request.getNoteId());
//        if (note == null) {
//            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
//        }
//        Comment comment = commentService.getById(request.getCommentId());
//        if (comment == null) {
//            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
//        }
//        Comment reply = commentConverter.replyCommentRequest2Comment(request);
//        commentService.replyComment(reply);
//        return ResponseResult.success(commentManager.toReplyResponse(reply));
//    }

}
