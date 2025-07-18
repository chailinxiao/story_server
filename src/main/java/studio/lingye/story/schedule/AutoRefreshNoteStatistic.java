package studio.lingye.story.schedule;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import studio.lingye.story.constant.enums.LikeTypeEnum;
import studio.lingye.story.model.po.Comment;
import studio.lingye.story.model.po.Like;
import studio.lingye.story.model.po.StoryNote;
import studio.lingye.story.service.ICommentService;
import studio.lingye.story.service.ILikeService;
import studio.lingye.story.service.IStoryNoteService;

import java.util.List;

@Component
public class AutoRefreshNoteStatistic {

    @Autowired
    private IStoryNoteService noteService;

    @Autowired
    private ICommentService commentService;

    @Autowired
    private ILikeService likeService;

//    @Scheduled(cron = "0 26 22 * * ?")
    public void refreshNoteStatistic() {
        List<StoryNote> list = noteService.lambdaQuery().list();

        list.forEach(e -> {
            Integer commentCount = commentService.lambdaQuery()
                    .eq(Comment::getCommentNoteId, e.getNoteId())
                    .count();

            Integer likeCount = likeService.lambdaQuery()
                    .eq(Like::getLikeType, LikeTypeEnum.NOTE.getCode())
                    .eq(Like::getLikeTargetId, e.getNoteId())
                    .count();

            noteService.lambdaUpdate()
                    .set(StoryNote::getNoteLikeCount, likeCount)
                    .set(StoryNote::getNoteCommentCount, commentCount)
                    .eq(StoryNote::getNoteId, e.getNoteId())
                    .update();

        });
    }

}
