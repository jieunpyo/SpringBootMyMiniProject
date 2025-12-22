package com.sist.web.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.stereotype.Repository;
import com.sist.web.vo.*;
@Mapper
@Repository
public interface TicketMapper {
	
	// 리스트 출력
	@Select("SELECT no, name, main_img, m_cate "
			+ "FROM time_ticket "
			+ "WHERE REGEXP_LIKE(m_cate,#{m_cate}) "
			+ "OFFSET #{start} ROWS FETCH NEXT 12 ROWS ONLY")
	public List<TicketVO> ticketListData(Map map);
	
	// 총 페이지
	@Select("SELECT CEIL(COUNT(*)/12.0) FROM time_ticket "
			+ "WHERE REGEXP_LIKE(m_cate,#{m_cate})")
	public int ticketTotalPage(String m_cate);
	
	// 인기 Top10
	@Select("SELECT name "
			+ "FROM (SELECT name "
			+ "FROM time_ticket "
			+ "ORDER BY no DESC) "
			+ "WHERE rownum<=10")
	public List<TicketVO> ticketTop10Data();
	
	// 상세 페이지
	@Select("SELECT * FROM time_ticket WHERE no = #{no}")
	public TicketVO ticketDetailData(int no);

}
