package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import studio.lingye.story.converter.StoryConverter;
import studio.lingye.story.manager.StoryManager;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.request.*;
import studio.lingye.story.model.response.StoryResponse;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.util.DateUtil;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;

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
    private StoryManager storyManager;

    @Autowired
    private StoryConverter storyConverter;

    /**
     * 详情
     * @param request
     * @return
     */
    @GetMapping("detail")
    public ResponseResult<StoryResponse> detail(StoryDetailRequest request) {
        Story story = storyService.getById(request.getStoryId());
        return ResponseResult.success(storyManager.story2Detail(story));
    }

    /**
     * 根据事件码查找
     */
    @GetMapping("detailByCode")
    public ResponseResult<StoryResponse> detailByCode(StoryDetailRequest request) {
        QueryWrapper<Story> storyQueryWrapper = new QueryWrapper<>();
        storyQueryWrapper.lambda().eq(Story::getStoryCode, request.getStoryCode());
        Story story = storyService.getBaseMapper().selectOne(storyQueryWrapper);
        if (story == null) {
            return ResponseResult.error(MessageCode.STORY_NOT_FOUND);
        }
        return ResponseResult.success(storyManager.story2Detail(story));
    }

    /**
     * 创建故事
     * @param request
     * @return
     */
    @PostMapping("create")
    public ResponseResult<Void> save(StoryCreateRequest request) {
        Story story = storyConverter.createStoryRequest2Story(request);
        if (request.getBeginTime() == null) {
            story.setStoryBeginTime(LocalDateTime.now());
        } else {
            story.setStoryBeginTime(DateUtil.toLocalDateTime(request.getBeginTime()));
        }
        storyService.create(story);
        return ResponseResult.success();
    }

    /**
     * 更新故事
     * @param request
     * @return
     */
    @PutMapping("update")
    public ResponseResult<Void> update(StoryUpdateRequest request) {
        Story story = storyService.getById(request.getId());
        if (story == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        Story forUpdate = new Story();
        forUpdate.setStoryId(request.getId());
        forUpdate.setStoryUpdateTime(LocalDateTime.now());
        if (StringUtils.isNotBlank(request.getName())) {
            forUpdate.setStoryName(request.getName());
        }
        if (StringUtils.isNotBlank(request.getDesc())) {
            forUpdate.setStoryDesc(request.getDesc());
        }
        if (StringUtils.isNotBlank(request.getCover())) {
            forUpdate.setStoryCover(request.getCover());
        }
        boolean update = storyService.updateById(forUpdate);
        if (!update) {
            return ResponseResult.error(MessageCode.SERVICE_ERROR);
        }
        return ResponseResult.success();
    }

}
