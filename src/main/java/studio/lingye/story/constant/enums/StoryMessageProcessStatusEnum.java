package studio.lingye.story.constant.enums;

import lombok.Getter;

@Getter
public enum StoryMessageProcessStatusEnum {

    NO(0, "不需要处理"),
    WAITING(1, "等待处理"),
    PROCESSED(2, "已处理");

    private final int code;

    private final String value;

    StoryMessageProcessStatusEnum(int code, String value) {
        this.code = code;
        this.value = value;
    }

}
