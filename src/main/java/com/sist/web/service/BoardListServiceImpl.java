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
	public List<BoardListVO> BoardListData(int start) {
		// TODO Auto-generated method stub
		return blMapper.BoardListData(start);
	}

	@Override
	public int BoardTotalPage() {
		// TODO Auto-generated method stub
		return blMapper.BoardTotalPage();
	}

	@Override
	public List<BoardListVO> BoardTop10Data() {
		// TODO Auto-generated method stub
		return blMapper.BoardTop10Data();
	}


}
