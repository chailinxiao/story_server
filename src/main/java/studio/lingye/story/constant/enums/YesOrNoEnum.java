package studio.lingye.story.constant.enums;

import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

/**
 * 是否类型枚举
 * @author chailinxiao
 **/
@Getter
public enum YesOrNoEnum {
    NO(0, "否"),
    YES(1, "是");

    private final int code;

    private final String value;

    YesOrNoEnum(int code, String value) {
        this.code = code;
        this.value = value;
    }

    public static YesOrNoEnum getEnumByValue(String value) {
        if (StringUtils.isEmpty(value)) {
            return null;
        }
        for (YesOrNoEnum type : YesOrNoEnum.values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        return null;
    }


    public static Integer getCodeByValue(String value) {
        if (StringUtils.isEmpty(value)) {
            return null;
        }
        for (YesOrNoEnum userType : YesOrNoEnum.values()) {
            if (userType.getValue().equals(value)) {
                return userType.getCode();
            }
        }
        return null;
    }

    public static String getValueByCode(Integer code) {
        if (code == null) {
            return null;
        }
        for (YesOrNoEnum value : YesOrNoEnum.values()) {
            if (value.code == code) {
                return value.value;
            }
        }
        return null;
    }

}
