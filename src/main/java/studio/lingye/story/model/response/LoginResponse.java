package studio.lingye.story.model.response;

import lombok.Data;

public class LoginResponse {

    @Data
    public static class Response {

        private String token;

        private Long userId;

        private UserResponse.DetailResponse user;

    }

}
