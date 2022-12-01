package studio.lingye.story.constant.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum NoteTopEnum {

    NONE(0, "不置顶"),
    PUBLIC(1, "广场置顶"),
    STORY(2, "故事置顶"),
    SELF(3, "自己置顶");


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
