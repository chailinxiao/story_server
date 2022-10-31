package studio.lingye.story.model.request;

import lombok.Data;
import studio.lingye.story.model.request.base.BaseRequest;

@Data
public class UpdateUserInfoRequest extends BaseRequest {

    /**
     * 用户昵称
     */
    private String userName;

    /**
     * 用户性别 0-报名 1-男 2-女
     */
    private Integer userSex;

    /**
     * 用户头像
     */
    private String userAvatar;

    private String userBrief;

}
