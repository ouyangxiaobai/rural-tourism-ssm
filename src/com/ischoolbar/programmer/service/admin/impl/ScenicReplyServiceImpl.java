package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.ScenicReplyDao;
import com.ischoolbar.programmer.entity.admin.ScenicReply;
import com.ischoolbar.programmer.service.admin.ScenicReplyService;
@Service
public class ScenicReplyServiceImpl implements ScenicReplyService {

	@Autowired
	private ScenicReplyDao scenicReplyDao;
	
	@Override
	public ScenicReply findById(Long id) {
		// TODO Auto-generated method stub
		return scenicReplyDao.findById(id);
	}

	@Override
	public int add(ScenicReply scenicReply) {
		// TODO Auto-generated method stub
		return scenicReplyDao.add(scenicReply);
	}

	@Override
	public int edit(ScenicReply scenicReply) {
		// TODO Auto-generated method stub
		return scenicReplyDao.edit(scenicReply);
	}

	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return scenicReplyDao.delete(ids);
	}

	@Override
	public List<ScenicReply> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return scenicReplyDao.findList(queryMap);
	}

	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return scenicReplyDao.getTotal(queryMap);
	}

	@Override
	public List<ScenicReply> findByCid(Long cid) {
		// TODO Auto-generated method stub
		return scenicReplyDao.findByCid(cid);
	}

	

}
