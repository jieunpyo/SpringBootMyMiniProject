package com.sist.web.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.sist.web.mapper.MusicMapper;
import com.sist.web.vo.MusicVO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MusicServiceImpl implements MusicService{
	private final MusicMapper mMapper;

	@Override
	public List<MusicVO> musicListData(Map map) {
		// TODO Auto-generated method stub
		return mMapper.musicListData(map);
	}

	@Override
	public int musicTotalData() {
		// TODO Auto-generated method stub
		return mMapper.musicTotalData();
	}

	@Override
	public MusicVO musicDetailData(int no) {
		// TODO Auto-generated method stub
		return mMapper.musicDetailData(no);
	}

}
