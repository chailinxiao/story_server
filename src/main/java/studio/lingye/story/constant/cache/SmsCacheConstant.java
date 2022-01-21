package studio.lingye.story.constant.cache;

public class SmsCacheConstant {

    public static String CODE_PREFIX = "story:code:";

    public static String DELIMITER = ":";

    public static String getCodeKey(String templateId, String code) {
        return new StringBuffer().append(CODE_PREFIX)
                .append(templateId).append(DELIMITER)
                .append(code)
                .toString();
    }

}
