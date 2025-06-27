package studio.lingye.story.manager;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import studio.lingye.story.converter.StoryConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.model.po.*;
import studio.lingye.story.model.request.StoryUserPageMoreUserRequest;
import studio.lingye.story.model.response.StoryResponse;
import studio.lingye.story.model.response.StoryUserResponse;
import studio.lingye.story.model.response.UserResponse;
import studio.lingye.story.service.*;
import studio.lingye.story.util.ResponseResult;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StoryManager {

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private IStoryAlbumService storyAlbumService;

    @Autowired
    private StoryConverter storyConverter;

    @Autowired
    private UserConverter userConverter;

    public List<StoryResponse> story2DetailList(List<Story> list) {
        List<StoryResponse> ret = new ArrayList<>();
        list.forEach(e -> {
            ret.add(story2Detail(e));
        });
        return ret;
    }

    public IPage<StoryResponse> storyUser2DetailPage(IPage<StoryUser> pageList) {
        List<StoryUser> storyUserList = pageList.getRecords();
        // 查询故事数据
        Set<Long> storyIdList = storyUserList.stream().map(StoryUser::getSuStoryId).collect(Collectors.toSet());
        List<Story> storyList = new ArrayList<>();
        if (!CollectionUtils.isEmpty(storyIdList)) {
            QueryWrapper<Story> storyQueryWrapper = new QueryWrapper<>();
            storyQueryWrapper.lambda().in(Story::getStoryId, storyIdList);
            storyList = storyService.list(storyQueryWrapper);
        }
        // 组装返回数据
        Map<Long, Story> collect = storyList.stream().collect(Collectors.toMap(Story::getStoryId, v -> v));
        return pageList.convert(e -> {
            if (collect.containsKey(e.getSuStoryId())) {
                Story story = collect.get(e.getSuStoryId());
                return story2Detail(story);
            } else {
                return new StoryResponse();
            }
        });
    }

    public StoryResponse story2Detail(Story story) {
        // 填充用户信息
        StoryUserPageMoreUserRequest storyUserPageMoreUserRequest = new StoryUserPageMoreUserRequest();
        storyUserPageMoreUserRequest.setStoryId(story.getStoryId());
        storyUserPageMoreUserRequest.setPageNum(1);
        storyUserPageMoreUserRequest.setPageSize(4);
        ResponseResult<IPage<StoryUserResponse>> iPageResponseResult = storyUserService.pageMoreUser(storyUserPageMoreUserRequest);
        IPage<StoryUserResponse> data = iPageResponseResult.getData();
        // 填充相册信息
        QueryWrapper<StoryAlbum> storyAlbumQueryWrapper = new QueryWrapper<>();
        storyAlbumQueryWrapper.lambda().eq(StoryAlbum::getSaStoryId, story.getStoryId());
        int albumNumber = storyAlbumService.count(storyAlbumQueryWrapper);
        // 组装返回
        StoryResponse response = storyConverter.storyPo2Response(story);
        response.setUserList(data.getRecords());
        response.setUserNumber(data.getTotal());
        response.setAlbumNumber(albumNumber);
        return response;
    }

}
