package com.sist.web.vo;

import lombok.Data;

/*
 * 	NO        NOT NULL NUMBER        
	CNO                NUMBER        
	RANK      NOT NULL NUMBER        
	TITLE     NOT NULL VARCHAR2(200) 
	SINGER    NOT NULL VARCHAR2(100) 
	ALBUM     NOT NULL VARCHAR2(200) 
	POSTER    NOT NULL VARCHAR2(260) 
	STATE              CHAR(6)       
	IDCREMENT          NUMBER        
	KEY                VARCHAR2(100) 
	HIT                NUMBER        
	LIKECOUNT          NUMBER  
 */
@Data
public class MusicVO {
	private int no;
	private int cno;
	private int rank;
	private String title;
	private String singer;
	private String album;
	private String poster;
	private String state;
	private int idcrement;
	private String key;
	private int hit;
	private int likecount;
}
