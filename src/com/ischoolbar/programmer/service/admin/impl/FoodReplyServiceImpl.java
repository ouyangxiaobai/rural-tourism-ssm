package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.FoodReplyDao;
import com.ischoolbar.programmer.entity.admin.FoodReply;
import com.ischoolbar.programmer.service.admin.FoodReplyService;
@Service
public class FoodReplyServiceImpl implements FoodReplyService {

	@Autowired
	private FoodReplyDao foodReplyDao;
	
	@Override
	public FoodReply findById(Long id) {
		// TODO Auto-generated method stub
		return foodReplyDao.findById(id);
	}

	@Override
	public int add(FoodReply foodReply) {
		// TODO Auto-generated method stub
		return foodReplyDao.add(foodReply);
	}

	@Override
	public int edit(FoodReply foodReply) {
		// TODO Auto-generated method stub
		return foodReplyDao.edit(foodReply);
	}

	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return foodReplyDao.delete(ids);
	}

	@Override
	public List<FoodReply> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return foodReplyDao.findList(queryMap);
	}

	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return foodReplyDao.getTotal(queryMap);
	}

	@Override
	public List<FoodReply> findByCid(Long cid) {
		// TODO Auto-generated method stub
		return foodReplyDao.findByCid(cid);
	}

	

}
