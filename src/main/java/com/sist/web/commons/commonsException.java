package com.sist.web.commons;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class commonsException {
	@ExceptionHandler(Exception.class)
	public void exception(Exception ex)
	{
		System.out.println("======== error =======");
		ex.printStackTrace();
	}
	@ExceptionHandler(Throwable.class)
	public void throwable(Throwable ex)
	{
		System.out.println("======== error =======");
		ex.printStackTrace();
	}
}
