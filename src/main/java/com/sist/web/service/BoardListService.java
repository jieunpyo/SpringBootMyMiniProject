package com.sist.web.service;

import java.util.List;

import com.sist.web.vo.BoardListVO;

public interface BoardListService {
	public List<BoardListVO> boardListData(int page);
	public int boardTotalPage();
	public List<BoardListVO> boardTop10Data();
}
