package studio.lingye.story.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.additional.update.impl.LambdaUpdateChainWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import studio.lingye.story.constant.enums.MessageStatusEnum;
import studio.lingye.story.converter.MessageConverter;
import studio.lingye.story.mapper.MessageMapper;
import studio.lingye.story.model.po.Message;
import studio.lingye.story.model.request.MessageRequest;
import studio.lingye.story.model.response.MessageResponse;
import studio.lingye.story.service.IMessageService;
import studio.lingye.story.util.ResponseResult;

@Service
public class MessageServiceImpl extends ServiceImpl<MessageMapper, Message> implements IMessageService {

    @Autowired
    private MessageConverter messageConverter;

    @Override
    public ResponseResult<IPage<MessageResponse.DetailResponse>> pageList(MessageRequest.QueryRequest request) {
        QueryWrapper<Message> queryWrapper = buildQueryWrapper(request);
        IPage<Message> page = this.page(new Page<>(request.getPageNum(), request.getPageSize()), queryWrapper);
        IPage<MessageResponse.DetailResponse> convert = page.convert(e -> {
            return messageConverter.entity2DetailResponse(e);
        });
        return ResponseResult.success(convert);
    }

    @Override
    public ResponseResult<Void> readAll(MessageRequest.QueryRequest request) {
        LambdaUpdateChainWrapper<Message> smUpdateWrapper = this.lambdaUpdate();
        smUpdateWrapper.eq(Message::getMessageUserId, request.getUserId());
        smUpdateWrapper.eq(Message::getMessageStatus, MessageStatusEnum.UNREAD.getCode());
        smUpdateWrapper.set(Message::getMessageStatus, MessageStatusEnum.READ.getCode());
        this.update(smUpdateWrapper);
        return ResponseResult.success();
    }

    private QueryWrapper<Message> buildQueryWrapper(MessageRequest.QueryRequest request) {
        QueryWrapper<Message> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Message::getMessageUserId, request.getUserId());
        return queryWrapper;
    }
}
