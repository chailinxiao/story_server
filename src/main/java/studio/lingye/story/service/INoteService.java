package studio.lingye.story.service;

import studio.lingye.story.model.po.Note;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.po.Story;

/**
 * <p>
 * 笔记信息表 服务类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
public interface INoteService extends IService<Note> {

    boolean publish(Note note, Story story);

    boolean update(Note note);

    boolean like(Long noteId, Long userId);

    boolean unlike(Long noteId, Long userId);

}
