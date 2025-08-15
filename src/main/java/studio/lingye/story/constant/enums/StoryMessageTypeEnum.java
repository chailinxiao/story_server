package studio.lingye.story.constant.enums;

import lombok.Getter;

@Getter
public enum StoryMessageTypeEnum {
    JOIN(0, "加入事件");

    private final int code;

    private final String value;

    StoryMessageTypeEnum(int code, String value) {
        this.code = code;
        this.value = value;
    }

}
