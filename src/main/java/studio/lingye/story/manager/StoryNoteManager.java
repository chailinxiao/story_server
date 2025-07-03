package studio.lingye.story.manager;

import com.baomidou.mybatisplus.core.metadata.IPage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import studio.lingye.story.constant.enums.LikeTypeEnum;
import studio.lingye.story.converter.StoryNoteConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.model.po.*;
import studio.lingye.story.model.response.StoryNoteResponse;
import studio.lingye.story.service.ILikeService;
import studio.lingye.story.service.IUserService;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StoryNoteManager {

    @Autowired
    private IUserService userService;

    @Autowired
    private ILikeService likeService;

    @Autowired
    private StoryNoteConverter storyNoteConverter;

    @Autowired
    private UserConverter userConverter;

    public IPage<StoryNoteResponse> convert2NoteResponseList(IPage<StoryNote> page, Long userId) {
        List<StoryNoteResponse> noteResponseList = toNoteResponseList(page.getRecords(), userId);
        Map<Long, StoryNoteResponse> storyNoteResponseMap = noteResponseList.stream().collect(Collectors.toMap(StoryNoteResponse::getNoteId, k -> k));
        return page.convert(e -> {
            return storyNoteResponseMap.get(e.getNoteId());
        });
    }

    public List<StoryNoteResponse> toNoteResponseList(List<StoryNote> list, Long userId) {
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

        List<StoryNoteResponse> retList = new ArrayList<>();
        list.forEach(e -> {
            StoryNoteResponse storyNoteResponse = storyNoteConverter.note2Response(e);
            if (userMap.containsKey(e.getNoteUserId())) {
                User user = userMap.get(e.getNoteUserId());
                storyNoteResponse.setUserInfo(userConverter.userPo2Response(user));
            }
            storyNoteResponse.setIsLike(0);
            if (likeMap.containsKey(e.getNoteId())) {
                storyNoteResponse.setIsLike(1);
            }
            retList.add(storyNoteResponse);
        });
        return retList;
    }

    public StoryNoteResponse toNoteResponse(StoryNote storyNote, Long userId) {
        StoryNoteResponse storyNoteResponse = storyNoteConverter.note2Response(storyNote);
        if (storyNoteResponse != null) {
            User user = userService.lambdaQuery()
                    .eq(User::getUserId, storyNote.getNoteUserId())
                    .one();
            if (user != null) {
                storyNoteResponse.setUserInfo(userConverter.userPo2Response(user));
            }

            Like like = likeService.lambdaQuery()
                    .eq(Like::getLikeType, LikeTypeEnum.NOTE.getCode())
                    .eq(Like::getLikeTargetId, storyNote.getNoteId())
                    .eq(Like::getLikeUserId, userId)
                    .one();
            storyNoteResponse.setIsLike(0);
            if (like != null) {
                storyNoteResponse.setIsLike(1);
            }
        }
        return storyNoteResponse;
    }

}
