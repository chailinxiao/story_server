package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.mapper.CommentMapper;
import studio.lingye.story.model.po.Comment;
import studio.lingye.story.model.po.StoryNote;
import studio.lingye.story.service.ICommentService;
import studio.lingye.story.service.IStoryNoteService;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements ICommentService {

    @Autowired
    private IStoryNoteService noteService;

    @Transactional
    @Override
    public boolean commentNote(Comment comment) {
        boolean save = this.save(comment);
        if (save) {
            noteService.lambdaUpdate()
                    .setSql("note_comment_count=note_comment_count+1")
                    .eq(StoryNote::getNoteId, comment.getCommentNoteId())
                    .update();
        }
        return save;
    }

    @Transactional
    @Override
    public boolean replyComment(Comment comment) {
        boolean save = this.save(comment);
        if (save) {
            noteService.lambdaUpdate()
                    .setSql("note_comment_count=note_comment_count+1")
                    .eq(StoryNote::getNoteId, comment.getCommentNoteId())
                    .update();

            this.lambdaUpdate()
                    .setSql("comment_reply_count=comment_reply_count+1")
                    .eq(Comment::getCommentId, comment.getCommentTargetId())
                    .update();
        }
        return save;
    }

}
