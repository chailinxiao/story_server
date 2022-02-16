package studio.lingye.story.service.impl;

import studio.lingye.story.model.po.Note;
import studio.lingye.story.mapper.NoteMapper;
import studio.lingye.story.service.INoteService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 笔记信息表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
@Service
public class NoteServiceImpl extends ServiceImpl<NoteMapper, Note> implements INoteService {

}
