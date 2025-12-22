package com.sist.web.vo;

import lombok.Data;
/*
 * 	NAME         VARCHAR2(1000) 
	CATE         VARCHAR2(1000) 문화
	M_CATE       VARCHAR2(1000) 카테고리
	MAIN_IMG     CLOB           메인 이미지
	SUB_IMG      CLOB           
	COM_NAME     VARCHAR2(1000) 컴퍼니
	RUNTIME      VARCHAR2(1000) 러닝타임
	PHONE        VARCHAR2(1000) 전화번호
	PARKING      VARCHAR2(1000) 주차
	ADDRESS      CLOB           주소
	AGE          VARCHAR2(1000) 연령대
	ABLE_DATE    VARCHAR2(1000) 연극 상영?시기
	P_OPTION     CLOB           옵션
	NO           NUMBER  
 */
@Data
public class TicketVO {
	private String name;
	private String cate;
	private String m_cate;
	private String main_img;
	private String sub_img;
	private String com_name;
	private String runtime;
	private String phone;
	private String parking;
	private String address;
	private String age;
	private String able_date;
	private String p_option;
	private int no;
}
