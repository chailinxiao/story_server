package studio.lingye.story.constant.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum StoryReadonlyEnum {

    NONE(0, "正常"),
    READONLY(1, "只读");

    @Getter
    Integer code;

    String text;

    public boolean is(Integer code) {
        if (code == null) {
            return false;
        }
        return this.code.equals(code);
    }

}
