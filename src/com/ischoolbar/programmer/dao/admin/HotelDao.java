package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.Hotel;

/**
 * 酒店dao
 * @author llq
 *
 */
@Repository
public interface HotelDao {
	public Hotel findByName(String name); //根据标题查询酒店
	public Hotel findById(@Param("id")Long id);//根据id查询酒店
	public int add(Hotel hotel);//添加酒店
	public int edit(Hotel hotel);//编辑酒店
	public int delete(String ids);//删除酒店
	public List<Hotel> findList(Map<String, Object> queryMap);//分页查询酒店
	public int getTotal(Map<String, Object> queryMap);//查询酒店总条数
	public List<Hotel> findTop5ByCreateTime();//根据创建时间查询酒店

}
