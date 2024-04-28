package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.additional.query.impl.LambdaQueryChainWrapper;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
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
import studio.lingye.story.model.response.StoryResponse;
import studio.lingye.story.model.response.UserResponse;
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
    public ResponseResult<List<UserResponse>> listUser(PageStoryUserRequest request) {
        if (request.getPageNum() == null) {
            request.setPageNum(1);
        }
        Page page = new Page(request.getPageNum(), request.getPageSize());
        IPage iPage = storyUserService.pageUserListByStoryId(page, request.getStoryId());
        return ResponseResult.success(userConverter.userPoList2Response(iPage.getRecords()));
    }

    @PostMapping("pagePhoto")
    public ResponseResult<List<StoryPhoto>> listPhoto(PageStoryPhotoRequest request) {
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

    @PostMapping("pageMore")
    public ResponseResult<IPage<StoryResponse>> pageMore(PageMoreStoryRequest request) {
        if (request.getLastId() == null) {
            request.setLastId(0L);
        }
        IPage<StoryUser> page = new Page<>(request.getPageNum(), request.getPageSize());
        LambdaQueryChainWrapper<StoryUser> queryWrapper = storyUserService.lambdaQuery();
        queryWrapper.eq(StoryUser::getSuUserId, request.getUserId());
        queryWrapper.orderByDesc(StoryUser::getSuStoryBeginTime);
        IPage<StoryUser> pageList = queryWrapper.page(page);
        return ResponseResult.success(storyManager.pageConvert(pageList));
    }

    @PostMapping("create")
    public ResponseResult<Void> save(CreateStoryRequest request) {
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
    public ResponseResult<Void> update(UpdateStoryRequest request) {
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

    @GetMapping("search")
    public ResponseResult<List<StoryResponse>> search(SearchStoryRequest request) {
        List<Story> list = storyService.lambdaQuery()
                .eq(Story::getStoryCode, request.getCode())
                .list();
        return ResponseResult.success(storyManager.storyListConvert(list));
    }

    @PostMapping("join")
    public ResponseResult<Void> join(JoinStoryRequest request) {
        Story story = storyService.lambdaQuery().eq(Story::getStoryCode, request.getStoryCode()).one();
        if (story == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        storyService.join(request.getUserId(), story.getStoryId());
        return ResponseResult.success();
    }

    @PostMapping("quit")
    public ResponseResult<Void> quit(QuitStoryRequest request) {
        storyService.quit(request.getStoryId(), request.getUserId());
        return ResponseResult.success();
    }

}
