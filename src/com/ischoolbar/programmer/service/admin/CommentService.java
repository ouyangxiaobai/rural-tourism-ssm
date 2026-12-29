package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.Comment;

/**
 * 风景评论接口
 * @author llq
 *
 */
@Service
public interface CommentService {
	public Comment findById(Long id);//根据id查询风景评论
	public int add(Comment comment);//添加风景评论
	public int edit(Comment comment);//编辑风景评论
	public int delete(String ids);//删除风景评论
	public List<Comment> findList(Map<String, Object> queryMap);//分页查询风景评论
	public int getTotal(Map<String, Object> queryMap);//查询风景评论总条数
	public List<Comment> findBySid(Long sid);//根据风景id查询留言
	public List<Comment> findByTouristId(Long tid);//根据游客id查询留言信息

}
