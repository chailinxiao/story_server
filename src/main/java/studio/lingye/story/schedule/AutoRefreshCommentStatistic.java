package studio.lingye.story.schedule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import studio.lingye.story.constant.enums.CommentTypeEnum;
import studio.lingye.story.model.po.Comment;
import studio.lingye.story.service.ICommentService;

import java.util.List;

@Component
public class AutoRefreshCommentStatistic {

    @Autowired
    private ICommentService commentService;

//    @Scheduled(cron = "0 32 22 * * ?")
    public void refreshCommentStatistic() {
        List<Comment> list = commentService.lambdaQuery()
                .eq(Comment::getCommentType, CommentTypeEnum.NOTE.getCode())
                .list();

        list.forEach(e -> {
            Integer replyCount = commentService.lambdaQuery()
                    .eq(Comment::getCommentType, CommentTypeEnum.COMMENT.getCode())
                    .eq(Comment::getCommentTargetId, e.getCommentId())
                    .count();

            commentService.lambdaUpdate()
                    .set(Comment::getCommentReplyCount, replyCount)
                    .eq(Comment::getCommentId, e.getCommentId())
                    .update();
        });
    }

}
