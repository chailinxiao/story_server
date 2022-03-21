package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.request.*;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;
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


    @PostMapping("list")
    public ResponseResult list(StoryListRequest request) {
        List<Story> list = storyService.lambdaQuery()
                .eq(Story::getStoryAdminId, request.getUserId())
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
        storyService.save(story);
        return ResponseResult.success();
    }

    @PostMapping("remove")
    public ResponseResult remove(RemoveStoryRequest request) {
        Story story = storyService.getById(request.getStoryId());
        if (story == null) {
            return ResponseResult.error(MessageCode.SERVICE_NOTE_NOT_FOUND);
        }
        storyService.removeById(request.getStoryId());
        return ResponseResult.success();
    }

}
