package com.sist.web.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sist.web.mapper.CommentMapper;
import com.sist.web.vo.CommentVO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService{
	private final CommentMapper cMapper;

	@Override
	public List<CommentVO> CommentListData(int cno, int type) {
		// TODO Auto-generated method stub
		return cMapper.CommentListData(cno, type);
	}

	@Override
	public void commentInsert(CommentVO vo) {
		// TODO Auto-generated method stub
		cMapper.commentInsert(vo);
	}

	@Override
	public void commentUpdate(int no, String msg) {
		// TODO Auto-generated method stub
		cMapper.commentUpdate(no, msg);
	}

	@Override
	public void commentDelete(int no) {
		// TODO Auto-generated method stub
		cMapper.commentDelete(no);
	}
	
	
}
