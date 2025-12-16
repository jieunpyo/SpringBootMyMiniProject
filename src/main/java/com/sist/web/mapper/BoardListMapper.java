package com.sist.web.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;
import com.sist.web.vo.*;
@Mapper
@Repository
public interface BoardListMapper {
	@Select("SELECT b_title,b_thumbnail,b_type "
			+ "FROM board "
			+ "WHERE b_type LIKE '%생활라이프%' "
			+ "ORDER BY b_id ASC "
			+ "OFFSET #{start} ROWS FETCH NEXT 12 ROWS ONLY")
	public List<BoardListVO> BoardListData(int start);
	
	@Select("SELECT CEIL(COUNT(*)/12.0) FROM board")
	public int BoardTotalPage();
}
