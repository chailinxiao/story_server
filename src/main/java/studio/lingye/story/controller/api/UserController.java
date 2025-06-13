package studio.lingye.story.controller.api;

import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import studio.lingye.story.constant.UniSmsConstant;
import studio.lingye.story.manager.SmsManager;
import studio.lingye.story.model.po.User;
import studio.lingye.story.model.request.ForgetPasswordRequest;
import studio.lingye.story.model.request.base.BaseRequest;
import studio.lingye.story.model.request.ChangeMobileRequest;
import studio.lingye.story.model.request.UpdateUserInfoRequest;
import studio.lingye.story.service.IUserService;
import studio.lingye.story.util.MessageCode;
import studio.lingye.story.util.ResponseResult;

import java.time.LocalDateTime;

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

    @Autowired
    private SmsManager smsManager;

    /**
     * 发送忘记密码短信
     * @param request
     * @return
     */
    @PostMapping("forget/sms")
    public ResponseResult<Void> forgetSms(BaseRequest request) {
        User one = userService.getById(request.getUserId());
        if (one == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        smsManager.sendVerifySms(UniSmsConstant.FORGET_TEMPLATE_ID, one.getUserMobile());
        return ResponseResult.success();
    }

    /**
     * 忘记密码
     * @param request
     * @return
     */
    @PostMapping("forget")
    public ResponseResult<Void> forget(ForgetPasswordRequest request) {
        User one = userService.getById(request.getUserId());
        if (one == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        boolean b = smsManager.checkVerifySms(UniSmsConstant.FORGET_TEMPLATE_ID, one.getUserMobile(), request.getCode());
        if (!b) {
            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
        }
        boolean update = userService.lambdaUpdate()
                .set(User::getUserPassword, DigestUtils.md5Hex(request.getPassword()))
                .eq(User::getUserId, request.getUserId())
                .update();
        if (!update) {
            return ResponseResult.error(MessageCode.SERVICE_ERROR);
        }
        return ResponseResult.success();
    }

    @PostMapping("/changeMobile/sms")
    public ResponseResult<Void> registerSms(String mobile) {
        User one = userService.lambdaQuery().eq(User::getUserMobile, mobile).one();
        if (one != null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_EXIST);
        }
        smsManager.sendVerifySms(UniSmsConstant.REGISTER_TEMPLATE_ID, mobile);
        return ResponseResult.success();
    }

    /**
     * 更改手机号
     * @param request
     * @return
     */
    @PostMapping("changeMobile")
    public ResponseResult<Void> changeMobile(ChangeMobileRequest request) {
        boolean b = smsManager.checkVerifySms(UniSmsConstant.REGISTER_TEMPLATE_ID, request.getMobile(), request.getCode());
        if (!b) {
            return ResponseResult.error(MessageCode.THIRD_SMS_CODE);
        }
        User user = userService.getById(request.getUserId());
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        boolean update = userService.lambdaUpdate()
                .set(User::getUserMobile, request.getMobile())
                .eq(User::getUserId, request.getUserId())
                .update();
        if (!update) {
            return ResponseResult.error(MessageCode.SERVICE_ERROR);
        }
        return ResponseResult.success();
    }

    /**
     *
     * @param request
     * @return
     */
    @PostMapping("update")
    public ResponseResult<Void> update(UpdateUserInfoRequest request) {
        User user = userService.getById(request.getUserId());
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        User forUpdate = new User();
        forUpdate.setUserId(user.getUserId());
        forUpdate.setUserUpdateTime(LocalDateTime.now());
        if (request.getUserSex() != null) {
            forUpdate.setUserSex(request.getUserSex());
        }
        if (StringUtils.isNotBlank(request.getUserName())) {
            forUpdate.setUserName(request.getUserName());
        }
        if (StringUtils.isNotBlank(request.getUserAvatar())) {
            forUpdate.setUserAvatar(request.getUserAvatar());
        }
        if (StringUtils.isNotBlank(request.getUserBrief())) {
            forUpdate.setUserBrief(request.getUserBrief());
        }
        boolean update = userService.updateById(forUpdate);
        if (!update) {
            return ResponseResult.error(MessageCode.SERVICE_ERROR);
        }
        return ResponseResult.success();
    }

    @GetMapping("detail")
    public ResponseResult<User> detail(BaseRequest request) {
        User user = userService.getById(request.getUserId());
        if (user == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        return ResponseResult.success(user);
    }

    /**
     * 注销
     * @param request
     * @return
     */
    @PostMapping("revoke")
    public ResponseResult<Void> revoke(ForgetPasswordRequest request) {
        User one = userService.getById(request.getUserId());
        if (one == null) {
            return ResponseResult.error(MessageCode.SERVICE_USER_NOT_FOUND);
        }
        if (!DigestUtils.md5Hex(request.getPassword()).equals(one.getUserPassword())) {
            return ResponseResult.error(MessageCode.SERVICE_USER_PASSWORD_ERROR);
        }
        userService.revoke(one);
        return ResponseResult.success();
    }

}
