package com.sist.web.vo;
/*
 * 	NO      NOT NULL NUMBER         
	NAME    NOT NULL VARCHAR2(51)   
	SUBJECT NOT NULL VARCHAR2(4000) 
	CONTENT NOT NULL CLOB           
	PWD     NOT NULL VARCHAR2(10)   
	REGDATE          DATE           
	HIT              NUMBER 
 */

import java.util.Date;

public interface BoardVO {
	public int getNo();
	public String getName();
	public String getSubject();
	public String getContent();
	public String getPwd();
	public String getDbday();
	public Date getRegdate();
	public int getHit();
}
