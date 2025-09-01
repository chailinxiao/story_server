package studio.lingye.story.service;

import studio.lingye.story.model.po.User;
import com.baomidou.mybatisplus.extension.service.IService;
import studio.lingye.story.model.request.UserRequest;
import studio.lingye.story.model.request.base.BaseRequest;
import studio.lingye.story.model.response.UserResponse;
import studio.lingye.story.util.ResponseResult;

/**
 * <p>
 * 用户信息表 服务类
 * </p>
 *
 * @author chailinxiao
 * @since 2022-01-17
 */
public interface IUserService extends IService<User> {

    /**
     * 保存用户信息
     * @param request
     * @return
     */
    ResponseResult<Void> saveUser(UserRequest.SaveRequest request);

    /**
     * 用户详情
     * @param request
     * @return
     */
    ResponseResult<UserResponse.DetailResponse> detail(UserRequest.QueryRequest request);

    /**
     * 注销
     * @param request
     * @return
     */
    ResponseResult<Void> revoke(UserRequest.ForgetPasswordRequest request);

    /**
     * 注册用户
     * @param user
     */
    void register(User user);

    /**
     * 未读消息
     * @param baseRequest
     * @return
     */
    ResponseResult<UserResponse.UnreadMsgResponse> unreadMsg(BaseRequest baseRequest);

    /**
     * 看板
     * @param baseRequest
     * @return
     */
    ResponseResult<UserResponse.DashboardResponse> dashboard(UserRequest.DashboardRequest baseRequest);
}
