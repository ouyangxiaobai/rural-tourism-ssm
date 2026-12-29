package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.VideoDao;
import com.ischoolbar.programmer.entity.admin.Video;
import com.ischoolbar.programmer.service.admin.VideoService;
@Service
public class VideoServiceImpl implements VideoService {

	@Autowired
	private VideoDao videoDao;

	/**
	 * 根据标题查询视频
	 */
	@Override
	public Video findByTitle(String title) {
		// TODO Auto-generated method stub
		return videoDao.findByTitle(title);
	}

	/**
	 * 添加视频信息
	 */
	@Override
	public int add(Video video) {
		// TODO Auto-generated method stub
		return videoDao.add(video);
	}

	/**
	 * 编辑视频信息
	 */
	@Override
	public int edit(Video video) {
		// TODO Auto-generated method stub
		return videoDao.edit(video);
	}

	/**
	 * 删除视频信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return videoDao.delete(ids);
	}

	/**
	 * 分页条件查询视频列表
	 */
	@Override
	public List<Video> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return videoDao.findList(queryMap);
	}

	/**
	 * 查询视频总条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return videoDao.getTotal(queryMap);
	}

	/**
	 * 根据id查询视频
	 */
	@Override
	public Video findById(Long id) {
		// TODO Auto-generated method stub
		return videoDao.findById(id);
	}

	@Override
	public List<Video> findByTid(Long tid) {
		// TODO Auto-generated method stub
		return videoDao.findByTid(tid);
	}



	
	

}
