package com.sist.web.service;

import java.util.List;

import com.sist.web.vo.BoardListVO;

public interface BoardListService {
	public List<BoardListVO> BoardListData(int page);
	public int BoardTotalPage();
	public List<BoardListVO> BoardTop10Data();
}
