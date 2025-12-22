package com.sist.web.service;

import java.util.List;
import java.util.Map;

import com.sist.web.vo.TicketVO;

public interface TicketService {
	public List<TicketVO> ticketListData(Map map);
	public int ticketTotalPage(String m_cate);
	public List<TicketVO> ticketTop10Data();
	public TicketVO ticketDetailData(int no);
}
