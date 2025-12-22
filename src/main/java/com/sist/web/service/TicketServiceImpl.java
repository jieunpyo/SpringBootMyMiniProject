package com.sist.web.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.sist.web.mapper.TicketMapper;
import com.sist.web.vo.TicketVO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TicketServiceImpl implements TicketService{
	private final TicketMapper tMapper;

	@Override
	public List<TicketVO> ticketListData(Map map) {
		// TODO Auto-generated method stub
		return tMapper.ticketListData(map);
	}

	@Override
	public int ticketTotalPage(String m_cate) {
		// TODO Auto-generated method stub
		return tMapper.ticketTotalPage(m_cate);
	}

	@Override
	public List<TicketVO> ticketTop10Data() {
		// TODO Auto-generated method stub
		return tMapper.ticketTop10Data();
	}

	@Override
	public TicketVO ticketDetailData(int no) {
		// TODO Auto-generated method stub
		return tMapper.ticketDetailData(no);
	}

}
