package studio.lingye.story.constant.cache;

import studio.lingye.story.constant.SystemConstant;

public class SmsCacheConstant {

    public static String CODE_PREFIX = "story:code:";

    public static Integer CODE_EXPIRED = 15 * 60;

    public static String CODE_FREQUENCY_PREFIX = "story:code:frequency:";

    public static Integer CODE_FREQUENCY_LIMIT = 5;

    public static String getCodeKey(String templateId, String code) {
        return new StringBuffer().append(CODE_PREFIX)
                .append(templateId).append(SystemConstant.REDIS_DELIMITER)
                .append(code)
                .toString();
    }

    public static String getCodeFrequencyKey(String templateId, String mobile, String day) {
        return new StringBuffer().append(CODE_FREQUENCY_PREFIX)
                .append(templateId).append(SystemConstant.REDIS_DELIMITER)
                .append(mobile).append(SystemConstant.REDIS_DELIMITER)
                .append(day)
                .toString();
    }

}
