package com.sist.web.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sist.web.service.TicketService;
import com.sist.web.vo.TicketVO;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class TicketController {
	private final TicketService tService;
	
	@GetMapping("/")
	public String lifeListData(@RequestParam(name="page", required = false) String page,
							  @RequestParam(name="m_cate", required = false) String m_cate, Model model) {
		if(page==null)
			page="1";
		if(m_cate==null)
			m_cate="연극/뮤지컬 - 대학로";

		int curpage=Integer.parseInt(page);
		int start=(curpage-1)*12;
		
		Map map=new HashMap();
		map.put("start", start);
		map.put("m_cate", m_cate);
		List<TicketVO> list=tService.ticketListData(map);
		int totalpage=tService.ticketTotalPage(m_cate);
		
		final int BLOCK=10;
		int startPage=((curpage-1)/BLOCK*BLOCK)+1;
		int endPage=((curpage-1)/BLOCK*BLOCK)+BLOCK;
		
		if(endPage>totalpage)
			endPage=totalpage;
		
		model.addAttribute("list", list);
		model.addAttribute("curpage", curpage);
		model.addAttribute("startPage", startPage);
		model.addAttribute("endPage", endPage);
		model.addAttribute("totalpage", totalpage);
		model.addAttribute("m_cate", m_cate);
		model.addAttribute("main_html", "main/home");
		
		return "main/main";
	}
	
	@GetMapping("/main/detail")
	public String mainDetailData(@RequestParam("no") int no, Model model,HttpSession session)
	{
		TicketVO vo=tService.ticketDetailData(no);
		String id = (String) session.getAttribute("id");
		if(id==null)
		{
			model.addAttribute("sessionId", "");
		}
		else
		{
			model.addAttribute("sessionId", id);
		}
		model.addAttribute("vo", vo);
		model.addAttribute("main_html", "main/detail");
		return "main/main";
	}

}
