package studio.lingye.story.service.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import studio.lingye.story.converter.StoryNoteConverter;
import studio.lingye.story.converter.UserConverter;
import studio.lingye.story.exception.CodeMessageException;
import studio.lingye.story.model.po.StoryNote;
import studio.lingye.story.mapper.StoryNoteMapper;
import studio.lingye.story.model.po.Story;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.StoryNoteRequest;
import studio.lingye.story.model.response.StoryNoteResponse;
import studio.lingye.story.model.response.UserResponse;
import studio.lingye.story.service.IStoryNoteService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import studio.lingye.story.service.IStoryService;
import studio.lingye.story.service.IUserService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 笔记信息表 服务实现类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-02-16
 */
@Service
public class StoryNoteServiceImpl extends ServiceImpl<StoryNoteMapper, StoryNote> implements IStoryNoteService {

    @Autowired
    private IUserService userService;

    @Autowired
    private IStoryService storyService;

    @Autowired
    private StoryNoteConverter storyNoteConverter;

    @Autowired
    private UserConverter userConverter;

    @Override
    public ResponseResult<IPage<StoryNoteResponse.DetailResponse>> pageList(StoryNoteRequest.QueryRequest request) {
        QueryWrapper<StoryNote> queryWrapper = buildQueryWrapper(request);
        queryWrapper.lambda().orderByDesc(StoryNote::getNoteId);
        IPage<StoryNote> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()), queryWrapper);

        List<StoryNoteResponse.DetailResponse> detailResponseList = toDetailResponseList(page.getRecords());
        Map<Long, StoryNoteResponse.DetailResponse> collect = detailResponseList.stream().collect(Collectors.toMap(StoryNoteResponse.DetailResponse::getNoteId, e -> e));

        IPage<StoryNoteResponse.DetailResponse> convert = page.convert(e -> {
            return collect.get(e.getNoteId());
        });
        return ResponseResult.success(convert);
    }
    @Override
    public ResponseResult<StoryNoteResponse.DetailResponse> detail(StoryNoteRequest.QueryRequest request) {
        StoryNote note = this.getById(request.getNoteId());
        if (note == null) {
            return ResponseResult.error(MessageCode.STORY_NOT_FOUND);
        }
        List<StoryNoteResponse.DetailResponse> detailResponseList = toDetailResponseList(Collections.singletonList(note));
        return ResponseResult.success(detailResponseList.get(0));
    }

    @Transactional
    @Override
    public ResponseResult<Void> publish(StoryNoteRequest.PublishRequest request) {
        Story story = storyService.getById(request.getStoryId());
        if (story == null) {
            throw new CodeMessageException(MessageCode.STORY_NOT_FOUND);
        }
        StoryNote note = storyNoteConverter.publishRequest2po(request);
        this.saveOrUpdate(note);
        return ResponseResult.success();
    }

    private List<StoryNoteResponse.DetailResponse> toDetailResponseList(List<StoryNote> list) {
        if (CollUtil.isEmpty(list)) {
            return Collections.emptyList();
        }
        Set<Long> userIdList = list.stream().map(StoryNote::getNoteUserId).collect(Collectors.toSet());
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.lambda().in(User::getUserId, userIdList);
        List<User> users = userService.getBaseMapper().selectList(userQueryWrapper);
        Map<Long, User> userMap = users.stream().collect(Collectors.toMap(User::getUserId, Function.identity()));

        List<StoryNoteResponse.DetailResponse> retList = new ArrayList<>();
        list.forEach(e -> {
            User user = userMap.get(e.getNoteUserId());
            UserResponse.DetailResponse userResponse = userConverter.entity2DetailResponse(user);

            StoryNoteResponse.DetailResponse detailResponse = storyNoteConverter.note2DetailResponse(e);
            detailResponse.setUserInfo(userResponse);
            retList.add(detailResponse);

        });
        return retList;
    }

    private QueryWrapper<StoryNote> buildQueryWrapper(StoryNoteRequest.QueryRequest queryRequest) {
        QueryWrapper<StoryNote> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(queryRequest.getTargetUserId() != null, StoryNote::getNoteUserId, queryRequest.getTargetUserId());
        return queryWrapper;
    }

}
