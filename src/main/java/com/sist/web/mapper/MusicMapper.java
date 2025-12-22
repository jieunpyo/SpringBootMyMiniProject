package com.sist.web.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import com.sist.web.vo.MusicVO;

@Mapper
@Repository
public interface MusicMapper {
	@Select("SELECT no, title, poster, num "
			+ "FROM (SELECT no, title, poster,rownum AS num "
			+ "FROM (SELECT no, title, poster "
			+ "FROM genie_music ORDER BY no ASC)) "
			+ "WHERE num BETWEEN #{start} AND #{end}")
	public List<MusicVO> musicListData(Map map);
	
	@Select("SELECT COUNT(*)/12.0 FROM genie_music")
	public int musicTotalData();
	
	@Select("SELECT * FROM genie_music WHERE no=#{no}")
	public MusicVO musicDetailData(int no);
	
}
