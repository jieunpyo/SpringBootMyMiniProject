package com.sist.web.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sist.web.mapper.BoardListMapper;
import com.sist.web.vo.BoardListVO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardListServiceImpl implements BoardListService{
	private final BoardListMapper BoardListMapper;

	@Override
	public List<BoardListVO> BoardListData(int start) {
		// TODO Auto-generated method stub
		return BoardListMapper.BoardListData(start);
	}

	@Override
	public int BoardTotalPage() {
		// TODO Auto-generated method stub
		return BoardListMapper.BoardTotalPage();
	}


}
