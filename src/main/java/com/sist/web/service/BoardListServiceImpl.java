package com.sist.web.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sist.web.mapper.BoardListMapper;
import com.sist.web.vo.BoardListVO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardListServiceImpl implements BoardListService{
	private final BoardListMapper blMapper;

	@Override
	public List<BoardListVO> boardListData(int start) {
		// TODO Auto-generated method stub
		return blMapper.boardListData(start);
	}

	@Override
	public int boardTotalPage() {
		// TODO Auto-generated method stub
		return blMapper.boardTotalPage();
	}

	@Override
	public List<BoardListVO> boardTop10Data() {
		// TODO Auto-generated method stub
		return blMapper.boardTop10Data();
	}


}
