package com.xiaoshen.xiaoshen.common;


/**
 * 错误码
 */
public enum ErrorCode {

	SUCCESS(0,"success",""),
	PARAMS_ERROR(4000,"请求参数错误",""),
	NULL_ERROR(4001,"请求参数为空",""),
	NO_LOGIN(40100,"用户未登录",""),
	NO_AUTH(40101,"没有权限",""),
	LOGIN_ERROR(4002,"登录失败",""),
	SYSTEM_ERROR(50000,"系统内部错误","");


	/**
	 * 状态码
	 */
	private final int code;

	/**
	 * 状态码信息
	 */
	private final String message;

	/**
	 * 描述错误信息
	 */
	private final String description;

	ErrorCode(int code, String message, String description) {
		this.code = code;
		this.message = message;
		this.description = description;
	}

	public int getCode() {
		return code;
	}

	public String getMessage() {
		return message;
	}

	public String getDescription() {
		return description;
	}
}
