package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.VideoReplyDao;
import com.ischoolbar.programmer.entity.admin.VideoReply;
import com.ischoolbar.programmer.service.admin.VideoReplyService;
@Service
public class VideoReplyServiceImpl implements VideoReplyService {

	@Autowired
	private VideoReplyDao videoReplyDao;
	
	@Override
	public VideoReply findById(Long id) {
		// TODO Auto-generated method stub
		return videoReplyDao.findById(id);
	}

	@Override
	public int add(VideoReply videoReply) {
		// TODO Auto-generated method stub
		return videoReplyDao.add(videoReply);
	}

	@Override
	public int edit(VideoReply videoReply) {
		// TODO Auto-generated method stub
		return videoReplyDao.edit(videoReply);
	}

	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return videoReplyDao.delete(ids);
	}

	@Override
	public List<VideoReply> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return videoReplyDao.findList(queryMap);
	}

	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return videoReplyDao.getTotal(queryMap);
	}

	@Override
	public List<VideoReply> findByCid(Long cid) {
		// TODO Auto-generated method stub
		return videoReplyDao.findByCid(cid);
	}

	

}
