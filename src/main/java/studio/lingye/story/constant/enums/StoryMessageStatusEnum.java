package studio.lingye.story.constant.enums;

import lombok.Getter;

@Getter
public enum StoryMessageStatusEnum {
    UNREAD(0, "未读"),
    READ(1, "已读");

    private final int code;

    private final String value;

    StoryMessageStatusEnum(int code, String value) {
        this.code = code;
        this.value = value;
    }

}
