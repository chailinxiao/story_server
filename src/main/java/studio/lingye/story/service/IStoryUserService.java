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
    ResponseResult<IPage<StoryResponse>> pageMoreStory(StoryUserPageMoreStoryRequest request);

    /**
     * 分页查询用户列表
     * @param request
     * @return
     */
    ResponseResult<IPage<StoryUserResponse>> pageMoreUser(StoryUserPageMoreUserRequest request);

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

}
