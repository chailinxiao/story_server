package studio.lingye.story.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import studio.lingye.story.model.po.StoryUser;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.request.*;
import studio.lingye.story.model.response.StoryResponse;
import studio.lingye.story.model.response.StoryUserResponse;
import studio.lingye.story.util.ResponseResult;

/**
 * <p>
 * 故事成员表 服务类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-03-20
 */
public interface IStoryUserService extends IService<StoryUser> {

    /**
     * 分页查询用户的事件
     * @param request
     * @return
     */
    ResponseResult<IPage<StoryUserResponse.DetailStoryResponse>> pageStoryList(StoryUserRequest.QueryRequest request);

    /**
     * 分页查询用户列表
     * @param request
     * @return
     */
    ResponseResult<IPage<StoryUserResponse.DetailUserResponse>> pageUserList(StoryUserRequest.QueryRequest request);

    /**
     * 事件详情
     * @param request
     * @return
     */
    ResponseResult<StoryUserResponse.DetailStoryResponse> detail(StoryUserRequest.QueryRequest request);

    /**
     * 保存
     * @param request
     * @return
     */
    ResponseResult<Void> saveStory(StoryUserRequest.SaveRequest request);

    /**
     * 保存
     * @param request
     * @return
     */
    ResponseResult<Void> setGroup(StoryUserRequest.SaveRequest request);

    /**
     * 加入事件
     * @param request
     * @return
     */
    ResponseResult<Void> join(StoryUserRequest.JoinRequest request);

    /**
     * 退出事件
     * @param request
     * @return
     */
    ResponseResult<Void> quit(StoryUserRequest.QuitRequest request);

    /**
     * 处理消息
     * @param request
     * @return
     */
    ResponseResult<Void> process(StoryMessageRequest.ProcessRequest request);

}
