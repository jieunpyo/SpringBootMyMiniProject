package com.sist.web.service;

import org.springframework.stereotype.Service;

import com.sist.web.mapper.MemberMapper;
import com.sist.web.vo.MemberVO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService{
	private final MemberMapper mMapper;

	@Override
	public MemberVO memberLogin(String id, String pwd) {
		// TODO Auto-generated method stub
		MemberVO vo=new MemberVO();
		int count=mMapper.memberCount(id);
		if(count==0) {
			vo.setMsg("NOID");
		} else {
			MemberVO lvo=mMapper.memberData(id);
			if(pwd.equals(lvo.getPwd()))
			{
				vo=lvo;
				vo.setMsg("OK");
			} else {
				vo.setMsg("NOPWD");
			}
		}
		return vo;
	}

}
