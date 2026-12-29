package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.Comment;

/**
 * 风景留言评论类dao
 * @author llq
 *
 */
@Repository
public interface CommentDao {
	public Comment findById(@Param("id")Long id);//根据id查询风景评论
	public int add(Comment comment);//添加风景评论
	public int edit(Comment comment);//编辑风景评论
	public int delete(String ids);//删除风景评论
	public List<Comment> findList(Map<String, Object> queryMap);//分页查询风景评论
	public int getTotal(Map<String, Object> queryMap);//查询风景评论总条数
	public List<Comment> findBySid(@Param("sid")Long sid);//根据风景id查询留言
	public List<Comment> findByTouristId(@Param("tid")Long tid);//根据游客id查询留言信息
}
