package studio.lingye.story.manager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import studio.lingye.story.constant.enums.LikeTypeEnum;
import studio.lingye.story.converter.NoteConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.model.po.Like;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.response.NoteResponse;
import studio.lingye.story.service.ILikeService;
import studio.lingye.story.service.IUserService;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class NoteManager {

    @Autowired
    private IUserService userService;

    @Autowired
    private ILikeService likeService;

    @Autowired
    private NoteConverter noteConverter;

    @Autowired
    private UserConverter userConverter;

    public List<NoteResponse> toNoteResponseList(List<Note> list, Long userId) {
        if (CollectionUtils.isEmpty(list)) {
            return Collections.emptyList();
        }

        Set<Long> noteIdList = new HashSet<>();
        Set<Long> userIdList = new HashSet<>();
        list.forEach(e -> {
            userIdList.add(e.getNoteUserId());
            noteIdList.add(e.getNoteId());
        });
        List<User> userList = userService.lambdaQuery().in(User::getUserId, userIdList).list();
        Map<Long, User> userMap = userList.stream().collect(Collectors.toMap(User::getUserId, e -> e));

        List<Like> likeList = likeService.lambdaQuery().eq(Like::getLikeUserId, userId)
                .eq(Like::getLikeType, LikeTypeEnum.NOTE.getCode())
                .in(Like::getLikeTargetId, noteIdList)
                .list();
        Map<Long, Like> likeMap = likeList.stream().collect(Collectors.toMap(Like::getLikeTargetId, e -> e));

        List<NoteResponse> retList = new ArrayList<>();
        list.forEach(e -> {
            NoteResponse noteResponse = noteConverter.note2Response(e);
            if (userMap.containsKey(e.getNoteUserId())) {
                User user = userMap.get(e.getNoteUserId());
                noteResponse.setUserInfo(userConverter.userPo2Response(user));
            }
            noteResponse.setIsLike(0);
            if (likeMap.containsKey(e.getNoteId())) {
                noteResponse.setIsLike(1);
            }
            retList.add(noteResponse);
        });
        return retList;
    }

    public NoteResponse toNoteResponse(Note note, Long userId) {
        NoteResponse noteResponse = noteConverter.note2Response(note);
        if (noteResponse != null) {
            User user = userService.lambdaQuery()
                    .eq(User::getUserId, note.getNoteUserId())
                    .one();
            if (user != null) {
                noteResponse.setUserInfo(userConverter.userPo2Response(user));
            }

            Like like = likeService.lambdaQuery()
                    .eq(Like::getLikeType, LikeTypeEnum.NOTE.getCode())
                    .eq(Like::getLikeTargetId, note.getNoteId())
                    .eq(Like::getLikeUserId, userId)
                    .one();
            noteResponse.setIsLike(0);
            if (like != null) {
                noteResponse.setIsLike(1);
            }
        }
        return noteResponse;
    }

}
