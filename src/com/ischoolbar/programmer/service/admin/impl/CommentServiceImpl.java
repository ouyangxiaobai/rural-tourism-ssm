package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.CommentDao;
import com.ischoolbar.programmer.dao.admin.ScenicReplyDao;
import com.ischoolbar.programmer.entity.admin.Comment;
import com.ischoolbar.programmer.entity.admin.ScenicReply;
import com.ischoolbar.programmer.service.admin.CommentService;
@Service
public class CommentServiceImpl implements CommentService {

	@Autowired
	private CommentDao commentDao;
	
	@Autowired
	private ScenicReplyDao scenicReplyDao;

	/**
	 * 添加风景评论信息
	 */
	@Override
	public int add(Comment comment) {
		// TODO Auto-generated method stub
		return commentDao.add(comment);
	}

	/**
	 * 编辑风景评论信息
	 */
	@Override
	public int edit(Comment comment) {
		// TODO Auto-generated method stub
		return commentDao.edit(comment);
	}

	/**
	 * 删除风景评论信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return commentDao.delete(ids);
	}

	/**
	 * 分页条件查询风景评论列表
	 */
	@Override
	public List<Comment> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return commentDao.findList(queryMap);
	}

	/**
	 * 查询风景评论总条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return commentDao.getTotal(queryMap);
	}

	/**
	 * 根据id查询风景评论
	 */
	@Override
	public Comment findById(Long id) {
		// TODO Auto-generated method stub
		return commentDao.findById(id);
	}

	@Override
	public List<Comment> findBySid(Long sid) {
		// TODO Auto-generated method stub
		List<Comment> findBySid = commentDao.findBySid(sid);
		for(Comment c:findBySid) {
			Long id = c.getId();
			List<ScenicReply> findByCid = scenicReplyDao.findByCid(id);
			c.setScenicReplyList(findByCid);
		}
		return findBySid;
	}

	@Override
	public List<Comment> findByTouristId(Long tid) {
		// TODO Auto-generated method stub
		return commentDao.findByTouristId(tid);
	}
	
	

}
