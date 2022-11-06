package studio.lingye.story.manager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import studio.lingye.story.converter.NoteConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.response.NoteResponse;
import studio.lingye.story.service.IUserService;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class NoteManager {

    @Autowired
    private IUserService userService;

    @Autowired
    private NoteConverter noteConverter;

    @Autowired
    private UserConverter userConverter;

    public List<NoteResponse> toNoteResponseList(List<Note> list) {
        if (CollectionUtils.isEmpty(list)) {
            return Collections.emptyList();
        }
        List<NoteResponse> retList = new ArrayList<>();
        Set<Long> userIdList = new HashSet<>();
        list.forEach(e -> {
            userIdList.add(e.getNoteUserId());
        });
        if (userIdList.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        List<User> userList = userService.lambdaQuery().in(User::getUserId, userIdList).list();
        Map<Long, User> collect = userList.stream().collect(Collectors.toMap(User::getUserId, e -> e));
        list.forEach(e -> {
            NoteResponse noteResponse = noteConverter.note2Response(e);
            if (collect.containsKey(e.getNoteUserId())) {
                User user = collect.get(e.getNoteUserId());
                noteResponse.setUserInfo(userConverter.userPo2Response(user));
            }
            retList.add(noteResponse);
        });
        return retList;
    }

    public NoteResponse toNoteResponse(Note note) {
        NoteResponse noteResponse = noteConverter.note2Response(note);
        if (noteResponse != null) {
            User user = userService.lambdaQuery()
                    .eq(User::getUserId, note.getNoteUserId())
                    .one();
            if (user != null) {
                noteResponse.setUserInfo(userConverter.userPo2Response(user));
            }
        }
        return noteResponse;
    }

}
