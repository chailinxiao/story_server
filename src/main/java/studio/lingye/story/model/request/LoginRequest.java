package studio.lingye.story.model.request;

import lombok.Data;

public class LoginRequest {

    @Data
    public static class UserRequest {

        private String loginName;

        private String password;

    }

    /**
     * 邮箱请求
     */
    @Data
    public static class MailRequest {

        private String mail;

        private String password;

        private String code;
    }

    /**
     * 短信请求
     */
    @Data
    public static class SmsRequest {

        private String mobile;

        private String password;

        private String code;
    }

}
