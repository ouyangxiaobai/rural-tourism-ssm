package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.FoodCommentDao;
import com.ischoolbar.programmer.dao.admin.FoodReplyDao;
import com.ischoolbar.programmer.entity.admin.FoodComment;
import com.ischoolbar.programmer.entity.admin.FoodReply;
import com.ischoolbar.programmer.service.admin.FoodCommentService;
@Service
public class FoodCommentServiceImpl implements FoodCommentService {

	@Autowired
	private FoodCommentDao foodCommentDao;
	
	@Autowired
	private FoodReplyDao foodReplyDao;

	/**
	 * 添加美食评论信息
	 */
	@Override
	public int add(FoodComment foodComment) {
		// TODO Auto-generated method stub
		return foodCommentDao.add(foodComment);
	}

	/**
	 * 删除美食评论信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return foodCommentDao.delete(ids);
	}

	/**
	 * 分页条件查询美食评论列表
	 */
	@Override
	public List<FoodComment> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return foodCommentDao.findList(queryMap);
	}

	/**
	 * 查询美食评论总条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return foodCommentDao.getTotal(queryMap);
	}

	/**
	 * 根据id查询美食评论
	 */
	@Override
	public FoodComment findById(Long id) {
		// TODO Auto-generated method stub
		return foodCommentDao.findById(id);
	}

	/**
	 * 根据美食id查询美食评论
	 */
	@Override
	public List<FoodComment> findByFid(Long fid) {
		// TODO Auto-generated method stub
		List<FoodComment> findByFid = foodCommentDao.findByFid(fid);
		for(FoodComment c:findByFid) {
			Long id = c.getId();
			List<FoodReply> findByCid = foodReplyDao.findByCid(id);
			c.setFoodReply(findByCid);
		}
		return findByFid;
	}

	/**
	 * 根据游客id查询评论信息
	 */
	@Override
	public List<FoodComment> findByTouristId(Long tid) {
		// TODO Auto-generated method stub
		return foodCommentDao.findByTouristId(tid);
	}

	
	

}
