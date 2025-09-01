package studio.lingye.story.constant.enums;

import lombok.Getter;

@Getter
public enum DressCategoryTypeEnum {

    STICK(1, "贴纸"),
    AVATAR(2, "头像框");

    private final int code;

    private final String value;

    DressCategoryTypeEnum(int code, String value) {
        this.code = code;
        this.value = value;
    }

}
