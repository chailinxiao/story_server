package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.mapper.CommentMapper;
import studio.lingye.story.model.po.Comment;
import studio.lingye.story.service.ICommentService;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements ICommentService {
}
