package studio.lingye.story.constant.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum NoteVisibilityEnum {

    PUBLIC(0, "广场可见"),
    STORY(1, "故事内可见"),
    SELF(2, "仅自己可见");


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
