package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.HotelComment;

/**
 * 酒店留言评论类dao
 * @author llq
 *
 */
@Repository
public interface HotelCommentDao {
	public HotelComment findById(@Param("id")Long id);//根据id查询酒店评论
	public int add(HotelComment comment);//添加酒店评论
	public int delete(String ids);//删除酒店评论
	public List<HotelComment> findList(Map<String, Object> queryMap);//分页查询酒店评论
	public int getTotal(Map<String, Object> queryMap);//查询酒店评论总条数
	public List<HotelComment> findByHid(@Param("hid")Long hid);//根据酒店id查询留言
	public List<HotelComment> findByTouristId(@Param("tid")Long tid);//根据游客id查询留言信息
}
