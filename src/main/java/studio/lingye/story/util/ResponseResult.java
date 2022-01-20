package studio.lingye.story.util;

import java.text.MessageFormat;

/**
 * @author chailinxiao
 * @param <T>
 */
public class ResponseResult<T> {
	
	private int code;
	
	private String msg;
	
	private T data ;

	public ResponseResult(int code, String msg, T data) {
		this.code = code;
		this.msg = msg;
		this.data = data;
	}

	public static <T> ResponseResult success() {
		return new ResponseResult(MessageCode.SUCCESS.getCode(), MessageCode.SUCCESS.getMessage(), null);
	}

	public static <T> ResponseResult success(T data) {
		return new ResponseResult(MessageCode.SUCCESS.getCode(), MessageCode.SUCCESS.getMessage(), data);
	}

	public static ResponseResult error(MessageCode messageCode) {
		return new ResponseResult(messageCode.getCode(), messageCode.getMessage(), null);
	}

	public static <T> ResponseResult<T> error(MessageCode messageCode, Object... args) {
		return new ResponseResult<>(messageCode.getCode(), MessageFormat.format(messageCode.getMessage(), args), null);
	}

	public static ResponseResult error(int code, String message) {
		return new ResponseResult(code, message, null);
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}
}
