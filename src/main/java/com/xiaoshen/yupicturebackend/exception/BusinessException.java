package com.xiaoshen.yupicturebackend.exception;
import lombok.Getter;
/**
 * @author xiaoshen
 * @date 2022/5/6 16:38
 */
@Getter
public class BusinessException extends RuntimeException{

	/**
	 * 错误码
	 */
	private final int code;

	public BusinessException(int code, String message) {
		super(message);
		this.code = code;
	}

	public BusinessException(ErrorCode errorCode) {
		super(errorCode.getMessage());
		this.code = errorCode.getCode();
	}

	public BusinessException(ErrorCode errorCode, String message) {
		super(message);
		this.code = errorCode.getCode();
	}
}
