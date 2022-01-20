package studio.lingye.story.util;

/**
 * @author chailinxiao
 * @param <T>
 */
public class Response<T> {
	
	private int code;
	
	private String msg;
	
	private T data ;

	public Response(int code, String msg, T data) {
		this.code = code;
		this.msg = msg;
		this.data = data;
	}

	public static <T> Response success() {
		return new Response(MessageCode.SUCCESS.getCode(), MessageCode.SUCCESS.getMessage(), null);
	}

	public static <T> Response success(T data) {
		return new Response(MessageCode.SUCCESS.getCode(), MessageCode.SUCCESS.getMessage(), data);
	}

	public static Response error(MessageCode messageCode) {
		return new Response(messageCode.getCode(), messageCode.getMessage(), null);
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
