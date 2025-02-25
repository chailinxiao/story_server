package studio.lingye.story.controller.api;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.additional.query.impl.LambdaQueryChainWrapper;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.converter.StoryConverter;
import studio.lingye.story.manager.StoryManager;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.po.StoryUser;
import studio.lingye.story.model.request.*;
import studio.lingye.story.model.request.base.BaseStoryRequest;
import studio.lingye.story.model.response.StoryResponse;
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

    @Autowired
    private IStoryService storyService;

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private StoryManager storyManager;

    @Autowired
    private StoryConverter storyConverter;

    /**
     * 加载更多事件
     * @param request
     * @return
     */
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
        return ResponseResult.success(storyManager.storyUser2DetailPage(pageList));
    }

    /**
     * 搜索
     * @param request
     * @return
     */
    @GetMapping("pageSearch")
    public ResponseResult<List<StoryResponse>> pageSearch(PageSearchStoryRequest request) {
        QueryWrapper<Story> storyQueryWrapper = new QueryWrapper<>();
        storyQueryWrapper.lambda().eq(Story::getStoryCode, request.getCode());
        List<Story> list = storyService.list(storyQueryWrapper);
        return ResponseResult.success(storyManager.story2DetailList(list));
    }

    /**
     * 详情
     * @param request
     * @return
     */
    @PostMapping("detail")
    public ResponseResult<StoryResponse> detail(BaseStoryRequest request) {
        Story story = storyService.getById(request.getStoryId());
        return ResponseResult.success(storyManager.story2Detail(story));
    }

    /**
     * 创建故事
     * @param request
     * @return
     */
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

    /**
     * 更新故事
     * @param request
     * @return
     */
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

}
