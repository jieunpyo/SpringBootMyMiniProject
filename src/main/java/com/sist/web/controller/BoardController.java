package com.sist.web.controller;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sist.web.dao.BoardRepository;
import com.sist.web.entity.BoardEntity;
import com.sist.web.vo.BoardUpdateVO;
import com.sist.web.vo.BoardVO;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
public class BoardController {
   private final BoardRepository bDao;
   
   // 게시판 리스트 출력
   @GetMapping("/board/list")
   public String boardListData(@RequestParam(name="page",required = false)String page,Model model)
   {
      if(page==null)
         page="1";
      int curpage=Integer.parseInt(page);
      int rowSize=10;
      int start=(rowSize*curpage)-(rowSize-1);
      int end=rowSize*curpage;
      int totalpage=bDao.boardTotalData();
      List<BoardVO> list=bDao.boardListData(start,end);
      
      model.addAttribute("list",list);
      model.addAttribute("curpage",curpage);
      model.addAttribute("totalpage",totalpage);
      model.addAttribute("main_html","board/list");
      return "main/main";
   }
   
   // 게시판 상세페이지 출력
   @GetMapping("/board/detail")
   public String boardDetailData(@RequestParam(name="no",required = false)int no,Model model)
   {
      BoardEntity vo=bDao.findByNo(no);
      
      vo.setHit(vo.getHit()+1);
      bDao.save(vo);
      
      vo=bDao.findByNo(no);
      model.addAttribute("vo", vo);
      model.addAttribute("main_html", "board/detail");
      
      return "main/main";
   }
   
   // 글쓰기
   @GetMapping("/board/insert")
   public String boardInsert(Model model)
   {
      model.addAttribute("main_html", "board/insert");
      return "main/main";
   }
   @PostMapping("/board/insert_ok")
   public String boardInsertOk(@ModelAttribute("vo") BoardEntity vo)
   {
      vo.setHit(0);
      vo.setRegdate(new Date());
      vo.setNo(bDao.getMax());
      bDao.save(vo);
      return "redirect:/board/list";
   }
   
   // 수정하기
   @GetMapping("/board/update")
   public String boardUPdate(@RequestParam("no") int no,Model model)
   {
      BoardUpdateVO vo=bDao.boardUpdateData(no);
      model.addAttribute("vo", vo);
      model.addAttribute("main_html", "board/update");
      return "main/main";
   }
   @PostMapping("/board/update_ok")
   public String boardUPdateOk(@ModelAttribute("vo") BoardEntity vo,Model model)
   {
      BoardEntity dbVO=bDao.findByNo(vo.getNo());
      String result="no";
      if(vo.getPwd().equals(dbVO.getPwd()))
      {
         vo.setNo(vo.getNo());
         vo.setHit(dbVO.getHit());
         bDao.save(vo);
         result="yes";
      }
      model.addAttribute("res", result);
      model.addAttribute("no", vo.getNo());
      return "board/update_ok";
   }
   
   // 삭제하기
   @GetMapping("/board/delete")
   public String boardDelete(@RequestParam("no") int no,Model model)
   {
      model.addAttribute("no", no);
      model.addAttribute("main_html", "board/delete");
      return "main/main";
   }
   @PostMapping("/board/delete_ok")
   public String boardDeleteOk(@RequestParam("no") int no, @RequestParam("pwd") String pwd,Model model)
   {
      String res="no";
      BoardEntity vo=bDao.findByNo(no);
      if(pwd.equals(vo.getPwd()))
      {
         res="yes";
         bDao.delete(vo);
      }
      model.addAttribute("res", res);
      return "board/delete_ok";
   }
}
