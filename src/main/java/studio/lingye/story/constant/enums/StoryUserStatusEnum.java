package studio.lingye.story.constant.enums;

import lombok.Getter;

@Getter
public enum StoryUserStatusEnum {
    WAITING(1, "等待通过"),
    PASS(0, "通过"),
    REJECT(2, "拒绝");

    private final int code;

    private final String value;

    StoryUserStatusEnum(int code, String value) {
        this.code = code;
        this.value = value;
    }

}
