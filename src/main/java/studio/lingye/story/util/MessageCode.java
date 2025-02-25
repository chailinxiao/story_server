package studio.lingye.story.util;

public enum MessageCode {

    SUCCESS(0, "成功"),

    /**
     * 大于10000,参数错误
     */
    PARAM_VALIDATE_FAILED(10001, "参数错误:{0}"),
    PARAM_MISSING_FAILED(10002, "参数缺失:{0}"),
    MAX_UPLOAD_SIZE_EXCEEDED(10003, "文件超过最大限制:{0}MB"),
    REQUEST_INVALID(11000, "请求无效"),

    /**
     * 大于20000,业务错误
     */

    SERVICE_ERROR(20000, "{0}"),
    SERVICE_INTERNAL_ERROR(20001, "系统开小差，请稍后再试"),

    SERVICE_USER_NOT_FOUND(21001, "用户不存在"),
    SERVICE_USER_PASSWORD_ERROR(21002, "用户名或密码错误"),
    SERVICE_USER_EXIST(21003, "用户已存在"),

    THIRD_SMS_ERROR(30000, "短信服务错误：{0}"),
    THIRD_SMS_FREQUENCY(30001, "短信发送次数超过限制"),
    THIRD_SMS_CODE(30002, "短信验证码错误"),

    SERVICE_NOTE_NOT_FOUND(40001, "笔记不存在"),

    STORY_USER_EXIST(51001, "已经加入该事件了"),

    /**
     * 大于90000,系统错误
     */
    SYSTEM_INTERNAL_ERROR(90000, "系统繁忙，请稍后再试"),

    /**
     * HTTP status code + 100000, 如：重定向-100302，页面不存在-100404 等等
     */
    HTTP_CODE_BASE(100000, "");

    private int code;

    private String message;

    MessageCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public static MessageCode getEnum(int code) {
        for (MessageCode enumItem : MessageCode.values()) {
            if (enumItem.getCode() == code) {
                return enumItem;
            }
        }
        return null;
    }

}
