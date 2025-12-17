package com.sist.web.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sist.web.dao.BoardRepository;
import com.sist.web.entity.BoardEntity;
import com.sist.web.vo.BoardVO;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class BoardController {
	private final BoardRepository bDao;
	@GetMapping("/board/list")
	public String BoardListData(@RequestParam(name="page",required = false)String page,Model model)
	{
		if(page==null)
			page="1";
		int curpage=Integer.parseInt(page);
		int rowSize=10;
		int start=(rowSize*curpage)-(rowSize-1);
		int end=rowSize*curpage;
		int totalpage=bDao.BoardTotalData();
		List<BoardVO> list=bDao.BoardListData(start,end);
		
		model.addAttribute("list",list);
		model.addAttribute("curpage",curpage);
		model.addAttribute("totalpage",totalpage);
		model.addAttribute("main_html","board/list");
		return "main/main";
	}
	@GetMapping("/board/detail")
	public String BoardDetailData(@RequestParam(name="no",required = false)int no,Model model)
	{
		BoardEntity vo=bDao.findByNo(no);
		
		vo.setHit(vo.getHit()+1);
		bDao.save(vo);
		
		vo=bDao.findByNo(no);
		model.addAttribute("vo", vo);
		model.addAttribute("main_html", "board/detail");
		
		return "main/main";
	}
	@GetMapping("board")
}
