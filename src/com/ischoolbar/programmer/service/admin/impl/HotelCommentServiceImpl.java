package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.HotelCommentDao;
import com.ischoolbar.programmer.dao.admin.HotelReplyDao;
import com.ischoolbar.programmer.entity.admin.HotelComment;
import com.ischoolbar.programmer.entity.admin.HotelReply;
import com.ischoolbar.programmer.service.admin.HotelCommentService;
@Service
public class HotelCommentServiceImpl implements HotelCommentService {

	@Autowired
	private HotelCommentDao hotelCommentDao;
	
	@Autowired
	private HotelReplyDao hotelReplyDao;

	/**
	 * 添加酒店评论信息
	 */
	@Override
	public int add(HotelComment hotelComment) {
		// TODO Auto-generated method stub
		return hotelCommentDao.add(hotelComment);
	}

	/**
	 * 删除酒店评论信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return hotelCommentDao.delete(ids);
	}

	/**
	 * 分页条件查询酒店评论列表
	 */
	@Override
	public List<HotelComment> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return hotelCommentDao.findList(queryMap);
	}

	/**
	 * 查询酒店评论总条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return hotelCommentDao.getTotal(queryMap);
	}

	/**
	 * 根据id查询酒店评论
	 */
	@Override
	public HotelComment findById(Long id) {
		// TODO Auto-generated method stub
		return hotelCommentDao.findById(id);
	}

	/**
	 * 根据酒店id查询酒店评论
	 */
	@Override
	public List<HotelComment> findByHid(Long hid) {
		// TODO Auto-generated method stub
		List<HotelComment> findByFid = hotelCommentDao.findByHid(hid);
		for(HotelComment c:findByFid) {
			Long id = c.getId();
			List<HotelReply> findByCid = hotelReplyDao.findByCid(id);
			c.setHotelReplies(findByCid);
		}
		return findByFid;
	}

	/**
	 * 根据游客id查询评论信息
	 */
	@Override
	public List<HotelComment> findByTouristId(Long tid) {
		// TODO Auto-generated method stub
		return hotelCommentDao.findByTouristId(tid);
	}

	
	

}
