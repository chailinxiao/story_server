package studio.lingye.story.util;

import lombok.Getter;
import lombok.Setter;

import java.text.MessageFormat;

/**
 * @author chailinxiao
 * @param <T>
 */
@Setter
@Getter
public class ResponseResult<T> {
	
	private int code;
	
	private String msg;
	
	private T data ;

	public ResponseResult(int code, String msg, T data) {
		this.code = code;
		this.msg = msg;
		this.data = data;
	}

	public static <T> ResponseResult<T> success() {
		return new ResponseResult<>(MessageCode.SUCCESS.getCode(), MessageCode.SUCCESS.getMessage(), null);
	}

	public static <T> ResponseResult<T> success(T data) {
		return new ResponseResult<>(MessageCode.SUCCESS.getCode(), MessageCode.SUCCESS.getMessage(), data);
	}

	public static <T> ResponseResult<T> error(MessageCode messageCode) {
		return new ResponseResult<>(messageCode.getCode(), messageCode.getMessage(), null);
	}

	public static <T> ResponseResult<T> error(MessageCode messageCode, Object... args) {
		return new ResponseResult<>(messageCode.getCode(), MessageFormat.format(messageCode.getMessage(), args), null);
	}

	public static <T> ResponseResult<T> error(int code, String message) {
		return new ResponseResult<>(code, message, null);
	}

}
