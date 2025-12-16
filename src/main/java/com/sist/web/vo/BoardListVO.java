package com.sist.web.vo;

import lombok.Data;
import lombok.RequiredArgsConstructor;

/*
 * 	B_ID          NOT NULL VARCHAR2(30)  
	U_S_ID                 NUMBER        
	B_FILTER               VARCHAR2(60)  
	B_TITLE                VARCHAR2(200) 
	B_CONTENT              CLOB          
	B_VIEW_COUNT           NUMBER        
	B_THUMBNAIL            VARCHAR2(200) 
	B_CREATEDAT            DATE          
	B_UPDATEDAT            DATE          
	B_PROD_ON_OFF          VARCHAR2(10)  
	B_STATUS               VARCHAR2(10)  
	B_TYPE                 VARCHAR2(20) 
 */
@Data
public class BoardListVO {
	private String b_id;
	private String b_title;
	private String b_thumbnail;
	private String b_type;
}
