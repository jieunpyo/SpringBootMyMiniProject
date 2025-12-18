package com.sist.web.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sist.web.service.MemberService;
import com.sist.web.vo.MemberVO;

import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class MemberRestController {
	private final MemberService mService;
	
	@GetMapping("/member/login_vue")
	public MemberVO memberLoginVue(@RequestParam("id")String id, @RequestParam("pwd")String pwd, HttpSession session)
	{
		MemberVO vo=mService.memberLogin(id, pwd);
		if(vo.getMsg().equals("OK")) {
			session.setAttribute("id",vo.getId());
			session.setAttribute("pwd", vo.getPwd());
		}
		return vo;
	}
	@GetMapping("/member/logout_vue")
	public String memberLogoutVue(HttpSession session)
	{
		String res="yes";
		session.invalidate();
		return res;
	}
}
