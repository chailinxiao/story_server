package studio.lingye.story.converter;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.mapstruct.ReportingPolicy;
import studio.lingye.story.model.po.Comment;
import studio.lingye.story.model.request.CommentNoteRequest;
import studio.lingye.story.model.request.ReplyCommentRequest;
import studio.lingye.story.model.response.CommentResponse;
import studio.lingye.story.model.response.ReplyResponse;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CommentConverter {

    @Mappings({
            @Mapping(target = "commentUserId", source = "userId"),
            @Mapping(target = "commentNoteId", source = "noteId"),
            @Mapping(target = "commentType", expression = "java(studio.lingye.story.constant.enums.CommentTypeEnum.NOTE.getCode())"),
            @Mapping(target = "commentContent", source = "content"),
            @Mapping(target = "commentReplyCount", constant = "0"),
            @Mapping(target = "commentCreateTime", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "commentUpdateTime", expression = "java(java.time.LocalDateTime.now())")
    })
    Comment commentNoteRequest2Comment(CommentNoteRequest commentNoteRequest);

    @Mappings({
            @Mapping(target = "commentUserId", source = "userId"),
            @Mapping(target = "commentNoteId", source = "noteId"),
            @Mapping(target = "commentType", expression = "java(studio.lingye.story.constant.enums.CommentTypeEnum.COMMENT.getCode())"),
            @Mapping(target = "commentContent", source = "content"),
            @Mapping(target = "commentTargetId", source = "commentId"),
            @Mapping(target = "commentTargetUserId", source = "targetUserId"),
            @Mapping(target = "commentCreateTime", expression = "java(java.time.LocalDateTime.now())"),
            @Mapping(target = "commentUpdateTime", expression = "java(java.time.LocalDateTime.now())")
    })
    Comment replyCommentRequest2Comment(ReplyCommentRequest replyCommentRequest);

    CommentResponse comment2Response(Comment comment);

    List<CommentResponse> commentList2Response(List<Comment> list);

    ReplyResponse comment2ReplyResponse(Comment comment);

}
