package studio.lingye.story.model.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import studio.lingye.story.model.request.base.BasePageRequest;
import studio.lingye.story.model.request.base.BaseRequest;

public class UserRequest {

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class QueryRequest extends BasePageRequest {

        private Long targetUserId;

    }

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class SaveRequest extends BaseRequest {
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

    @Data
    @EqualsAndHashCode(callSuper = true)
    public static class ForgetPasswordRequest extends BaseRequest {

        private String password;

        private String code;

    }

    @Data
    @EqualsAndHashCode(callSuper = true)
    @ApiModel(value = "看板请求")
    public static class DashboardRequest extends BaseRequest {

        @ApiModelProperty(value = "朋友ID")
        private String friendIds;

    }

}
