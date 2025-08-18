package studio.lingye.story.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.jiguang.sdk.api.PushApi;
import cn.jiguang.sdk.bean.push.PushSendParam;
import cn.jiguang.sdk.bean.push.audience.Audience;
import cn.jiguang.sdk.bean.push.message.custom.CustomMessage;
import cn.jiguang.sdk.enums.platform.Platform;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.additional.update.impl.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.mapstruct.ap.internal.model.assignment.UpdateWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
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

import java.util.*;
import java.util.stream.Collectors;

@Service
public class StoryMessageServiceImpl extends ServiceImpl<StoryMessageMapper, StoryMessage> implements IStoryMessageService {

    @Autowired
    private StoryMessageConverter storyMessageConverter;

    @Autowired
    private IStoryUserService storyUserService;

    @Autowired
    private PushApi pushApi;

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
        smUpdateWrapper.update();
        return  ResponseResult.success();
    }

    @Override
    public ResponseResult<Void> readAll(StoryMessageRequest.QueryRequest request) {
        LambdaUpdateChainWrapper<StoryMessage> smUpdateWrapper = this.lambdaUpdate();
        smUpdateWrapper.eq(StoryMessage::getSmUserId, request.getUserId());
        smUpdateWrapper.eq(StoryMessage::getSmStatus, StoryMessageStatusEnum.UNREAD.getCode());
        smUpdateWrapper.set(StoryMessage::getSmStatus, StoryMessageStatusEnum.READ.getCode());
        smUpdateWrapper.update();
        return ResponseResult.success();
    }

    @Transactional
    @Override
    public void send(List<StoryMessage> list) {
        if (CollUtil.isEmpty(list)) {
            return;
        }
        this.saveBatch(list);
        // 推送
        List<String> aliasList = list.stream().map(e -> {
            return "user_" + e.getSmUserId();
        }).collect(Collectors.toList());
        StoryMessage storyMessage = list.get(0);
        PushSendParam pushSendParam = new PushSendParam();
        // 通知内容
        Map<String, Object> extrasMap = new HashMap<>();
        extrasMap.put("smType", storyMessage.getSmType());
        CustomMessage customMessage = new CustomMessage();
        customMessage.setTitle(storyMessage.getSmTitle());
        customMessage.setContent(storyMessage.getSmContent());
        customMessage.setContentType("sm");
        customMessage.setExtras(extrasMap);
        pushSendParam.setCustom(customMessage);
        // 目标人群
        Audience audience = new Audience();
        audience.setAliasList(aliasList);
        // 指定目标
        pushSendParam.setAudience(audience);
        // 指定平台
        pushSendParam.setPlatform(Arrays.asList(Platform.android, Platform.ios));
        pushApi.send(pushSendParam);
    }

    private QueryWrapper<StoryMessage> buildQueryWrapper(StoryMessageRequest.QueryRequest request) {
        QueryWrapper<StoryMessage> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(StoryMessage::getSmUserId, request.getUserId());
        return queryWrapper;
    }
}
