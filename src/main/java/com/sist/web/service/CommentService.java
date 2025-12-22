package com.sist.web.service;

import java.util.List;

import com.sist.web.vo.CommentVO;

public interface CommentService {
	public List<CommentVO> CommentListData(int cno, int type);
	public void commentInsert(CommentVO vo);
	public void commentUpdate(int no, String msg);
	public void commentDelete(int no);
}
