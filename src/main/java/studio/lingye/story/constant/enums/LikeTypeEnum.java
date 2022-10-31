package studio.lingye.story.constant.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
public enum LikeTypeEnum {

    NOTE(0, "笔记"),
    COMMENT(1, "评论"),
    REPLY(2, "回复");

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
