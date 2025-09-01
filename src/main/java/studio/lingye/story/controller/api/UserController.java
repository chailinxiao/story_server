package studio.lingye.story.controller.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import studio.lingye.story.model.request.UserRequest;
import studio.lingye.story.model.request.base.BaseRequest;
import studio.lingye.story.model.response.UserResponse;
import studio.lingye.story.service.IUserService;
import studio.lingye.story.util.ResponseResult;

/**
 * <p>
 * 用户信息表 前端控制器
 * </p>
 *
 * @author chailinxiao
 * @since 2022-01-17
 */
@RestController
@RequestMapping("api/user")
public class UserController {

    @Autowired
    private IUserService userService;

    /**
     *
     * @param request
     * @return
     */
    @PostMapping("save")
    public ResponseResult<Void> saveUser(UserRequest.SaveRequest request) {
       return userService.saveUser(request);
    }

    /**
     * 用户详情
     * @param request
     * @return
     */
    @GetMapping("detail")
    public ResponseResult<UserResponse.DetailResponse> detail(UserRequest.QueryRequest request) {
        return userService.detail(request);
    }

    /**
     * 注销
     * @param request
     * @return
     */
    @DeleteMapping("revoke")
    public ResponseResult<Void> revoke(UserRequest.ForgetPasswordRequest request) {
        return userService.revoke(request);
    }

    /**
     * 未读消息
     * @param baseRequest
     * @return
     */
    @GetMapping("unreadMsg")
    public ResponseResult<UserResponse.UnreadMsgResponse> unreadMsg(BaseRequest baseRequest) {
        return userService.unreadMsg(baseRequest);
    }

    /**
     * 看板
     * @param baseRequest
     * @return
     */
    @GetMapping("dashboard")
    public ResponseResult<UserResponse.DashboardResponse> dashboard(UserRequest.DashboardRequest baseRequest) {
        return userService.dashboard(baseRequest);
    }

}
