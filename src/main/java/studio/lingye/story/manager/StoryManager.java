package studio.lingye.story.manager;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import studio.lingye.story.constant.enums.StoryReadonlyEnum;
import studio.lingye.story.converter.NoteConverter;
import studio.lingye.story.converter.StoryConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.model.po.Collection;
import studio.lingye.story.model.po.Note;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.response.UserResponse;
import studio.lingye.story.model.response.UserStoryResponse;
import studio.lingye.story.service.INoteService;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.service.IStoryUserService;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StoryManager {

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private INoteService noteService;

    @Autowired
    private StoryConverter storyConverter;

    @Autowired
    private UserConverter userConverter;

    @Autowired
    private NoteConverter noteConverter;

    public IPage<UserStoryResponse> pageConvertSimple(IPage<StoryUser> pageList) {
        Set<Long> storyIdList = new HashSet<>();
        pageList.getRecords().forEach(e -> {
            storyIdList.add(e.getSuStoryId());
        });

        List<Story> storyList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(storyIdList)) {
            storyList = storyService.lambdaQuery()
                    .in(Story::getStoryId, storyIdList)
                    .list();
        }
        Map<Long, Story> collect = storyList.stream().collect(Collectors.toMap(Story::getStoryId, v -> v));

        IPage<UserStoryResponse> convert = pageList.convert(e -> {
            UserStoryResponse response = storyConverter.storyUserPo2Response(e);
            // 填充故事信息
            if (collect.containsKey(e.getSuStoryId())) {
                Story story = collect.get(e.getSuStoryId());
                response.setStoryName(story.getStoryName());
                response.setStoryDesc(story.getStoryDesc());
                response.setStoryCover(story.getStoryCover());
                response.setStoryCode(story.getStoryCode());
            }
            return response;
        });
        return convert;
    }


    public IPage<UserStoryResponse> pageConvert(IPage<StoryUser> pageList) {
        Set<Long> storyIdList = new HashSet<>();
        pageList.getRecords().forEach(e -> {
            storyIdList.add(e.getSuStoryId());
        });

        List<Story> storyList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(storyIdList)) {
            storyList = storyService.lambdaQuery()
                    .in(Story::getStoryId, storyIdList)
                    .list();
        }
        Map<Long, Story> collect = storyList.stream().collect(Collectors.toMap(Story::getStoryId, v -> v));

        IPage<UserStoryResponse> convert = pageList.convert(e -> {
            UserStoryResponse response = storyConverter.storyUserPo2Response(e);
            // 填充故事信息
            if (collect.containsKey(e.getSuStoryId())) {
                Story story = collect.get(e.getSuStoryId());
                response.setStoryName(story.getStoryName());
                response.setStoryDesc(story.getStoryDesc());
                response.setStoryCover(story.getStoryCover());
                response.setStoryCode(story.getStoryCode());
            }
            // 填充用户信息
            IPage<User> userIPage = storyUserService.pageUserListByStoryId(new Page(1, 3), e.getSuStoryId());
            IPage<UserResponse> userResponseIPage = userIPage.convert(user -> userConverter.userPo2Response(user));
            response.setUserList(userResponseIPage.getRecords());
            response.setStoryUserNumber(userResponseIPage.getTotal());
            // 填充笔记信息
            Note note = noteService.lambdaQuery()
                    .eq(Note::getNoteStoryId, e.getSuStoryId())
                    .orderByDesc(Note::getNoteCreateTime)
                    .last("limit 1")
                    .one();
            response.setLatestNote(noteConverter.note2Response(note));
            return response;
        });
        return convert;
    }

}
