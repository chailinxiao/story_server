package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Comment;
import studio.lingye.story.model.response.CommentResponse;
import studio.lingye.story.model.response.ReplyResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CommentConverter {

    CommentResponse comment2Response(Comment comment);

    List<CommentResponse> commentList2Response(List<Comment> list);

    ReplyResponse comment2ReplyResponse(Comment comment);

}
