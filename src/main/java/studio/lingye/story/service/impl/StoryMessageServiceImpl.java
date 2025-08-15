package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.additional.update.impl.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.mapstruct.ap.internal.model.assignment.UpdateWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import studio.lingye.story.constant.enums.StoryMessageProcessStatusEnum;
import studio.lingye.story.constant.enums.StoryMessageStatusEnum;
import studio.lingye.story.constant.enums.StoryMessageTypeEnum;
import studio.lingye.story.converter.StoryMessageConverter;
import studio.lingye.story.mapper.StoryMessageMapper;
import studio.lingye.story.model.po.StoryMessage;
import studio.lingye.story.model.request.StoryMessageRequest;
import studio.lingye.story.model.response.StoryMessageResponse;
import studio.lingye.story.service.IStoryMessageService;
import studio.lingye.story.service.IStoryUserService;
import studio.lingye.story.util.ResponseResult;

@Service
public class StoryMessageServiceImpl extends ServiceImpl<StoryMessageMapper, StoryMessage> implements IStoryMessageService {

    @Autowired
    private StoryMessageConverter storyMessageConverter;

    @Autowired
    private IStoryUserService storyUserService;

    @Override
    public ResponseResult<IPage<StoryMessageResponse.DetailResponse>> pageList(StoryMessageRequest.QueryRequest request) {
        QueryWrapper<StoryMessage> queryWrapper = buildQueryWrapper(request);
        IPage<StoryMessage> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()), queryWrapper);
        IPage<StoryMessageResponse.DetailResponse> convert = page.convert(e -> {
            return storyMessageConverter.entity2DetailResponse(e);
        });
        return ResponseResult.success(convert);
    }

    @Override
    public ResponseResult<Void> process(StoryMessageRequest.ProcessRequest request) {
        StoryMessage sm = this.getById(request.getSmId());
        request.setTargetId(sm.getSmTargetId());
        if (sm.getSmType() == StoryMessageTypeEnum.JOIN.getCode()) {
            storyUserService.process(request);
        }
        LambdaUpdateChainWrapper<StoryMessage> smUpdateWrapper = this.lambdaUpdate();
        smUpdateWrapper.eq(StoryMessage::getSmTargetId, sm.getSmTargetId());
        smUpdateWrapper.eq(StoryMessage::getSmType, sm.getSmType());
        smUpdateWrapper.eq(StoryMessage::getSmProcessStatus, StoryMessageProcessStatusEnum.WAITING.getCode());
        smUpdateWrapper.set(StoryMessage::getSmProcessStatus, StoryMessageProcessStatusEnum.PROCESSED.getCode());
        this.update(smUpdateWrapper);
        return  ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> readAll(StoryMessageRequest.QueryRequest request) {
        LambdaUpdateChainWrapper<StoryMessage> smUpdateWrapper = this.lambdaUpdate();
        smUpdateWrapper.eq(StoryMessage::getSmUserId, request.getUserId());
        smUpdateWrapper.eq(StoryMessage::getSmStatus, StoryMessageStatusEnum.UNREAD.getCode());
        smUpdateWrapper.set(StoryMessage::getSmStatus, StoryMessageStatusEnum.READ.getCode());
        this.update(smUpdateWrapper);
        return ResponseResult.success();
    }

    private QueryWrapper<StoryMessage> buildQueryWrapper(StoryMessageRequest.QueryRequest request) {
        QueryWrapper<StoryMessage> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StoryMessage::getSmUserId, request.getUserId());
        return queryWrapper;
    }
}
