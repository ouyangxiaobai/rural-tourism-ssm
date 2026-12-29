package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.FoodReply;

/**
 * 美食留言回复类dao
 * @author llq
 *
 */
@Repository
public interface FoodReplyDao {
	public FoodReply findById(@Param("id")Long id);//根据id查询美食评论回复
	public int add(FoodReply foodReply);//添加美食评论回复
	public int edit(FoodReply foodReply);//编辑美食评论回复
	public int delete(String ids);//删除美食评论回复
	public List<FoodReply> findList(Map<String, Object> queryMap);//分页查询美食评论
	public int getTotal(Map<String, Object> queryMap);//查询美食评论总条数
	public List<FoodReply> findByCid(@Param("cid")Long cid);//根据留言id查询评论
}
