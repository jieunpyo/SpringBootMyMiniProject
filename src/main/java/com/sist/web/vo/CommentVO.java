package com.sist.web.vo;
/*
 * 	NO      NOT NULL NUMBER         
	CNO              NUMBER         
	TYPE             NUMBER         
	ID               VARCHAR2(20)   
	NAME    NOT NULL VARCHAR2(51)   
	MSG     NOT NULL VARCHAR2(4000) 
	REGDATE          DATE   
 */

import java.util.Date;

import lombok.Data;
@Data
public class CommentVO {
	private int no;
	private int cno;
	private int type;
	private String id;
	private String name;
	private String msg;
	private String dbday;
	private Date regdate;

}
