package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.HotelReplyDao;
import com.ischoolbar.programmer.entity.admin.HotelReply;
import com.ischoolbar.programmer.service.admin.HotelReplyService;
@Service
public class HotelReplyServiceImpl implements HotelReplyService {

	@Autowired
	private HotelReplyDao hotelReplyDao;
	
	@Override
	public HotelReply findById(Long id) {
		// TODO Auto-generated method stub
		return hotelReplyDao.findById(id);
	}

	@Override
	public int add(HotelReply hotelReply) {
		// TODO Auto-generated method stub
		return hotelReplyDao.add(hotelReply);
	}

	@Override
	public int edit(HotelReply hotelReply) {
		// TODO Auto-generated method stub
		return hotelReplyDao.edit(hotelReply);
	}

	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return hotelReplyDao.delete(ids);
	}

	@Override
	public List<HotelReply> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return hotelReplyDao.findList(queryMap);
	}

	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return hotelReplyDao.getTotal(queryMap);
	}

	@Override
	public List<HotelReply> findByCid(Long cid) {
		// TODO Auto-generated method stub
		return hotelReplyDao.findByCid(cid);
	}

	

}
