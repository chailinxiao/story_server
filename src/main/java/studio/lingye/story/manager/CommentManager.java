package studio.lingye.story.manager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import studio.lingye.story.constant.enums.CommentTypeEnum;
import studio.lingye.story.converter.CommentConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.model.po.Comment;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.response.CommentResponse;
import studio.lingye.story.model.response.ReplyResponse;
import studio.lingye.story.service.ICommentService;
import studio.lingye.story.service.IUserService;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CommentManager {

    @Autowired
    private ICommentService commentService;

    @Autowired
    private IUserService userService;

    @Autowired
    private CommentConverter commentConverter;

    @Autowired
    private UserConverter userConverter;

    public CommentResponse toCommentResponse(Comment comment) {
        CommentResponse commentResponse = commentConverter.comment2Response(comment);
        User user = userService.getById(comment.getCommentUserId());
        commentResponse.setCommentUserInfo(userConverter.userPo2Response(user));
        List<Comment> reply = new ArrayList<>();
        if (commentResponse.getCommentReplyCount() > 0) {
            reply = commentService.lambdaQuery()
                    .eq(Comment::getCommentType, CommentTypeEnum.COMMENT.getCode())
                    .eq(Comment::getCommentTargetId, comment.getCommentId())
                    .orderByDesc(Comment::getCommentId)
                    .last("limit 3")
                    .list();
        }
        commentResponse.setReplyList(toReplyResponse(reply));
        return commentResponse;
    }

    public List<CommentResponse> toCommentResponse(List<Comment> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Collections.emptyList();
        }
        List<CommentResponse> retList = new ArrayList<>();
        Set<Long> userIdList = new HashSet<>();
        list.forEach(e -> {
            userIdList.add(e.getCommentUserId());
        });
        if (userIdList.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        List<User> userList = userService.lambdaQuery().in(User::getUserId, userIdList).list();
        Map<Long, User> collect = userList.stream().collect(Collectors.toMap(User::getUserId, e -> e));
        list.forEach(e -> {
            CommentResponse commentResponse = commentConverter.comment2Response(e);
            if (collect.containsKey(e.getCommentUserId())) {
                User user = collect.get(e.getCommentUserId());
                commentResponse.setCommentUserInfo(userConverter.userPo2Response(user));
            }
            List<Comment> reply = new ArrayList<>();
            if (commentResponse.getCommentReplyCount() > 0) {
                reply = commentService.lambdaQuery()
                        .eq(Comment::getCommentType, CommentTypeEnum.COMMENT.getCode())
                        .eq(Comment::getCommentTargetId, e.getCommentId())
                        .orderByDesc(Comment::getCommentId)
                        .last("limit 3")
                        .list();
            }
            commentResponse.setReplyList(toReplyResponse(reply));
            retList.add(commentResponse);
        });
        return retList;
    }

    public ReplyResponse toReplyResponse(Comment comment) {
        ReplyResponse replyResponse = commentConverter.comment2ReplyResponse(comment);
        User user = userService.getById(comment.getCommentUserId());
        replyResponse.setCommentUserInfo(userConverter.userPo2Response(user));
        if (comment.getCommentTargetUserId() != null && comment.getCommentTargetUserId() != comment.getCommentUserId()) {
            User targetUser = userService.getById(comment.getCommentTargetUserId());
            replyResponse.setReplyUserInfo(userConverter.userPo2Response(targetUser));
        }
        return replyResponse;
    }

    public List<ReplyResponse> toReplyResponse(List<Comment> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Collections.emptyList();
        }
        List<ReplyResponse> retList = new ArrayList<>();
        Set<Long> userIdList = new HashSet<>();
        list.forEach(e -> {
            userIdList.add(e.getCommentUserId());
            userIdList.add(e.getCommentTargetUserId());
        });
        if (userIdList.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        List<User> userList = userService.lambdaQuery().in(User::getUserId, userIdList).list();
        Map<Long, User> collect = userList.stream().collect(Collectors.toMap(User::getUserId, e -> e));
        list.forEach(e -> {
            ReplyResponse replyResponse = commentConverter.comment2ReplyResponse(e);
            if (collect.containsKey(e.getCommentUserId())) {
                User user = collect.get(e.getCommentUserId());
                replyResponse.setCommentUserInfo(userConverter.userPo2Response(user));
            }
            if (collect.containsKey(e.getCommentTargetUserId())) {
                User user = collect.get(e.getCommentTargetUserId());
                replyResponse.setReplyUserInfo(userConverter.userPo2Response(user));
            }
            retList.add(replyResponse);
        });
        return retList;
    }

}
