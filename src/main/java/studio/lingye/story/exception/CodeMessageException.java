package studio.lingye.story.exception;

import studio.lingye.story.util.MessageCode;

import java.text.MessageFormat;

/**
 * @author "Jiance Qin"
 * @date 2014年8月7日
 * @time 下午5:26:28
 * @desc
 */
public class CodeMessageException extends RuntimeException {

    private int code;

    public int getCode() {
        return code;
    }

    public CodeMessageException() {

    }

    public CodeMessageException(String message) {
        super(message);
        this.code = MessageCode.SERVICE_INTERNAL_ERROR.getCode();
    }

    public CodeMessageException(int code, String message) {
        super(message);
        this.code = code;
    }

    public CodeMessageException(Throwable cause) {
        super(cause);
        this.code = MessageCode.SERVICE_INTERNAL_ERROR.getCode();
    }

    public CodeMessageException(String message, Throwable cause) {
        super(message, cause);
        this.code = MessageCode.SERVICE_INTERNAL_ERROR.getCode();
    }

    public CodeMessageException(MessageCode messageCode) {
        super(messageCode.getMessage());
        this.code = messageCode.getCode();
    }

    public CodeMessageException(MessageCode messageCode, Object... args) {
        super(MessageFormat.format(messageCode.getMessage(), args));
        this.code = messageCode.getCode();
    }

}
