package studio.lingye.story.model.request;

import studio.lingye.story.model.request.base.BaseRequest;

public class SetPasswordRequest extends BaseRequest {

    private String password;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
