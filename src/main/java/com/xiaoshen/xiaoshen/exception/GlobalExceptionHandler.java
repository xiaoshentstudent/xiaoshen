package com.xiaoshen.xiaoshen.exception;

import com.xiaoshen.xiaoshen.common.BaseResponse;
import com.xiaoshen.xiaoshen.common.ErrorCode;
import com.xiaoshen.xiaoshen.common.ResultUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(BusinessException.class)
	public BaseResponse businessExceptionHandler(BusinessException e) {
		log.error("runtimeException" + e.getMessage());
		return ResultUtils.error(e.getCode(),e.getMessage(),e.getDescription());
	}
	@ExceptionHandler(RuntimeException.class)
	public BaseResponse runtimeExceptionHandler(BusinessException e) {
		log.error("runtimeException" + e);
		return ResultUtils.error(ErrorCode.SYSTEM_ERROR,"");
	}



}
