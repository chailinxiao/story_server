package studio.lingye.story.service;

import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Comment;

public interface ICommentService extends IService<Comment> {

    boolean commentNote(Comment comment);

    boolean replyComment(Comment comment);

}
