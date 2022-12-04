package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.converter.StoryConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.manager.StoryManager;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.po.StoryPhoto;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.model.request.*;
import studio.lingye.story.service.IStoryPhotoService;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.service.IStoryUserService;
import studio.lingye.story.util.DateUtil;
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

    private static final Logger logger = LoggerFactory.getLogger(StoryController.class);

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private IStoryPhotoService storyPhotoService;

    @Autowired
    private StoryManager storyManager;

    @Autowired
    private UserConverter userConverter;

    @Autowired
    private StoryConverter storyConverter;

    @PostMapping("pageUser")
    public ResponseResult listUser(PageStoryUserRequest request) {
        if (request.getPageNum() == null) {
            request.setPageNum(1);
        }
        Page page = new Page(request.getPageNum(), request.getPageSize());
        IPage iPage = storyUserService.pageUserListByStoryId(page, request.getStoryId());
        return ResponseResult.success(userConverter.userPoList2Response(iPage.getRecords()));
    }

    @PostMapping("pagePhoto")
    public ResponseResult listPhoto(PageStoryPhotoRequest request) {
        if (request.getLastId() == null) {
            request.setLastId(0L);
        }
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("sp_story_id", request.getStoryId());
        queryWrapper.lt(request.getLastId() > 0, "sp_id", request.getLastId());
        queryWrapper.orderByDesc("sp_id");
        queryWrapper.last("limit " + request.getPageSize());
        List<StoryPhoto> list = storyPhotoService.list(queryWrapper);
        return ResponseResult.success(list);
    }

    @PostMapping("pageMoreSimple")
    public ResponseResult pageMoreSimple(PageMoreStoryRequest request) {
        if (request.getLastId() == null) {
            request.setLastId(0L);
        }
        IPage<StoryUser> page = new Page<>(request.getPageNum(), request.getPageSize());
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("su_user_id", request.getUserId());
        queryWrapper.orderByDesc("su_story_begin_time");
        IPage<StoryUser> pageList = storyUserService.page(page, queryWrapper);
        return ResponseResult.success(storyManager.pageConvertSimple(pageList));
    }

    @PostMapping("pageMore")
    public ResponseResult pageMore(PageMoreStoryRequest request) {
        if (request.getLastId() == null) {
            request.setLastId(0L);
        }
        IPage<StoryUser> page = new Page<>(request.getPageNum(), request.getPageSize());
        QueryWrapper queryWrapper = new QueryWrapper();
        queryWrapper.eq("su_user_id", request.getUserId());
        queryWrapper.orderByDesc("su_story_begin_time");
        IPage<StoryUser> pageList = storyUserService.page(page, queryWrapper);
        return ResponseResult.success(storyManager.pageConvert(pageList));
    }

    @PostMapping("create")
    public ResponseResult save(CreateStoryRequest request) {
        Story story = storyConverter.createStoryRequest2Story(request);
        if (request.getBeginTime() == null) {
            story.setStoryBeginTime(LocalDateTime.now());
        } else {
            story.setStoryBeginTime(DateUtil.toLocalDateTime(request.getBeginTime()));
        }
        storyService.create(story);
        return ResponseResult.success();
    }

    @PostMapping("update")
    public ResponseResult update(UpdateStoryRequest request) {
        Story story = storyService.getById(request.getStoryId());
        if (story == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        Story forUpdate = new Story();
        forUpdate.setStoryId(request.getStoryId());
        forUpdate.setStoryUpdateTime(LocalDateTime.now());
        if (StringUtils.isNotBlank(request.getStoryName())) {
            forUpdate.setStoryName(request.getStoryName());
        }
        if (StringUtils.isNotBlank(request.getStoryDesc())) {
            forUpdate.setStoryDesc(request.getStoryDesc());
        }
        if (StringUtils.isNotBlank(request.getStoryCover())) {
            forUpdate.setStoryCover(request.getStoryCover());
        }
        boolean update = storyService.updateById(forUpdate);
        if (!update) {
            return ResponseResult.error(MessageCode.SERVICE_ERROR);
        }
        return ResponseResult.success();
    }

    @PostMapping("join")
    public ResponseResult join(JoinStoryRequest request) {
        storyService.join(request.getUserId(), request.getCode());
        return ResponseResult.success();
    }

    @PostMapping("quit")
    public ResponseResult quit(QuitStoryRequest request) {
        storyService.quit(request.getStoryId(), request.getUserId());
        return ResponseResult.success();
    }

}
