package studio.lingye.story.manager;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import studio.lingye.story.converter.StoryConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.model.po.*;
import studio.lingye.story.model.response.StoryResponse;
import studio.lingye.story.model.response.UserResponse;
import studio.lingye.story.service.IAlbumService;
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
    private IAlbumService albumService;

    @Autowired
    private StoryConverter storyConverter;

    @Autowired
    private UserConverter userConverter;

    public List<StoryResponse> storyListConvert(List<Story> list) {
        List<StoryResponse> ret = new ArrayList<>();
        list.forEach(e -> {
            ret.add(converterDetail(e));
        });
        return ret;
    }

    public IPage<StoryResponse> pageConvert(IPage<StoryUser> pageList) {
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

        IPage<StoryResponse> convert = pageList.convert(e -> {
            if (collect.containsKey(e.getSuStoryId())) {
                Story story = collect.get(e.getSuStoryId());
                StoryResponse response = converterDetail(story);
                return response;
            } else {
                return new StoryResponse();
            }
        });
        return convert;
    }

    private StoryResponse converterDetail(Story story) {
        StoryResponse response = storyConverter.storyPo2Response(story);
        // 填充用户信息
        IPage<User> userIPage = storyUserService.pageUserListByStoryId(new Page(1, 3), story.getStoryId());
        IPage<UserResponse> userResponseIPage = userIPage.convert(user -> userConverter.userPo2Response(user));
        response.setUserList(userResponseIPage.getRecords());
        response.setUserNumber(userResponseIPage.getTotal());
        // 填充笔记信息
        Integer noteNumber = noteService.lambdaQuery()
                .eq(Note::getNoteStoryId, story.getStoryId())
                .count();
        response.setNoteNumber(noteNumber);
        // 填充相册信息
        Integer albumNumber = albumService.lambdaQuery()
                .eq(Album::getAlbumStoryId, story.getStoryId())
                .count();
        response.setAlbumNumber(albumNumber);
        return response;
    }

}
