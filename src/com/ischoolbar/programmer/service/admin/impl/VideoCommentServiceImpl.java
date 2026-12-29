package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.VideoCommentDao;
import com.ischoolbar.programmer.dao.admin.VideoReplyDao;
import com.ischoolbar.programmer.entity.admin.VideoComment;
import com.ischoolbar.programmer.entity.admin.VideoReply;
import com.ischoolbar.programmer.service.admin.VideoCommentService;
@Service
public class VideoCommentServiceImpl implements VideoCommentService {

	@Autowired
	private VideoCommentDao videoCommentDao;
	
	@Autowired
	private VideoReplyDao videoReplyDao;

	/**
	 * 添加视频评论信息
	 */
	@Override
	public int add(VideoComment videoComment) {
		// TODO Auto-generated method stub
		return videoCommentDao.add(videoComment);
	}

	/**
	 * 删除视频评论信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return videoCommentDao.delete(ids);
	}

	/**
	 * 分页条件查询视频评论列表
	 */
	@Override
	public List<VideoComment> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return videoCommentDao.findList(queryMap);
	}

	/**
	 * 查询视频评论总条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return videoCommentDao.getTotal(queryMap);
	}

	/**
	 * 根据id查询视频评论
	 */
	@Override
	public VideoComment findById(Long id) {
		// TODO Auto-generated method stub
		return videoCommentDao.findById(id);
	}

	/**
	 * 根据视频id查询视频评论
	 */
	@Override
	public List<VideoComment> findByVid(Long vid) {
		// TODO Auto-generated method stub
		List<VideoComment> findByVid = videoCommentDao.findByVid(vid);
		for(VideoComment c:findByVid) {
			Long id = c.getId();
			List<VideoReply> findByCid = videoReplyDao.findByCid(id);
			c.setVideoReply(findByCid);
		}
		return findByVid;
	}

	/**
	 * 根据游客id查询评论信息
	 */
	@Override
	public List<VideoComment> findByTouristId(Long tid) {
		// TODO Auto-generated method stub
		return videoCommentDao.findByTouristId(tid);
	}

	
	

}
