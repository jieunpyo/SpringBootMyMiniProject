package com.sist.web.controller;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sist.web.service.MusicService;
import com.sist.web.vo.MusicVO;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class MusicController {
	private final MusicService mService;
	
	@GetMapping("/music/list")
	public String musicListData(@RequestParam(name="page",required = false) String page, Model model)
	{
		if (page==null)
			page="1";
		
		int curpage=Integer.parseInt(page);
		int rowSize=12;
		int start=(rowSize*curpage)-(rowSize-1);
		int end=rowSize*curpage;

		Map map=new HashMap();
		map.put("start", start);
		map.put("end", end);
		
		List<MusicVO> list=mService.musicListData(map);
		int totalpage=mService.musicTotalData();
		
		final int BLOCK=12;
		int startPage=((curpage-1)/BLOCK*BLOCK)+1;
		int endPage=((curpage-1)/BLOCK*BLOCK)+BLOCK;
		
		if(endPage>totalpage)
			endPage=totalpage;
		
		model.addAttribute("list", list);
		model.addAttribute("curpage", curpage);
		model.addAttribute("startPage", startPage);
		model.addAttribute("endPage", endPage);
		model.addAttribute("totalpage", totalpage);
		model.addAttribute("main_html", "music/list");
		
		return "main/main";
	}
	
	@GetMapping("music/detail")
	public String musicDetailData(@RequestParam(name="no",required = false) int no, Model model)
	{
		MusicVO vo=mService.musicDetailData(no);
		model.addAttribute("vo", vo);
		model.addAttribute("main_html", "music/detail");
		return "main/main";
	}
}
