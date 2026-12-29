package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.FoodComment;

/**
 * 美食留言评论类dao
 * @author llq
 *
 */
@Repository
public interface FoodCommentDao {
	public FoodComment findById(@Param("id")Long id);//根据id查询美食评论
	public int add(FoodComment comment);//添加美食评论
	public int delete(String ids);//删除美食评论
	public List<FoodComment> findList(Map<String, Object> queryMap);//分页查询美食评论
	public int getTotal(Map<String, Object> queryMap);//查询美食评论总条数
	public List<FoodComment> findByFid(@Param("fid")Long fid);//根据美食id查询留言
	public List<FoodComment> findByTouristId(@Param("tid")Long tid);//根据游客id查询留言信息
}
