package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.po.StoryPhoto;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.model.request.*;
import studio.lingye.story.service.IStoryPhotoService;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.service.IStoryUserService;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

/**
 * <p>
 * 故事信息表 前端控制器
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
@RestController
@RequestMapping("/api/story")
public class StoryController {

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private IStoryPhotoService storyPhotoService;

    @PostMapping("list")
    public ResponseResult list(ListStoryRequest request) {
        List<Story> list = storyService.lambdaQuery()
                .eq(Story::getStoryAdminId, request.getUserId())
                .list();
        return ResponseResult.success(list);
    }

    @PostMapping("listUser")
    public ResponseResult listUser(ListStoryUserRequest request) {
        List<StoryUser> list = storyUserService.lambdaQuery()
                .eq(StoryUser::getSuStoryId, request.getStoryId())
                .list();
        return ResponseResult.success(list);
    }

    @PostMapping("listPhoto")
    public ResponseResult listPhoto(ListStoryPhotoRequest request) {
        List<StoryPhoto> list = storyPhotoService.lambdaQuery()
                .eq(StoryPhoto::getSpStoryId, request.getStoryId())
                .list();
        return ResponseResult.success(list);
    }

    @PostMapping("save")
    public ResponseResult save(SaveStoryRequest request) {
        Story story = new Story();
        story.setStoryAdminId(request.getUserId());
        story.setStoryName(request.getName());
        story.setStoryCreateTime(LocalDateTime.now());
        story.setStoryUpdateTime(LocalDateTime.now());
        storyService.create(story);
        return ResponseResult.success();
    }

    @PostMapping("join")
    public ResponseResult join(JoinStoryRequest request) {
        storyService.join(request.getUserId(), request.getStoryId());
        return ResponseResult.success();
    }

    @PostMapping("quit")
    public ResponseResult quit(QuitStoryRequest request) {
        storyService.quit(request.getStoryId(), request.getUserId());
        return ResponseResult.success();
    }

    @PostMapping("addPhoto")
    public ResponseResult addPhoto(AddStoryPhotoRequest request) {
        String[] split = request.getPhotoStr().split(",");
        List<String> strings = Arrays.asList(split);
        storyService.addPhoto(request.getUserId(), request.getStoryId(), strings);
        return ResponseResult.success();
    }

}
