package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.NoticeDao;
import com.ischoolbar.programmer.entity.admin.Notice;
import com.ischoolbar.programmer.service.admin.NoticeService;
@Service
public class NoticeServiceImpl implements NoticeService {

	@Autowired
	private NoticeDao noticeDao;

	/**
	 * 根据标题查询通知
	 */
	@Override
	public Notice findByTitle(String title) {
		// TODO Auto-generated method stub
		return noticeDao.findByTitle(title);
	}

	/**
	 * 添加通知信息
	 */
	@Override
	public int add(Notice notice) {
		// TODO Auto-generated method stub
		return noticeDao.add(notice);
	}

	/**
	 * 编辑通知信息
	 */
	@Override
	public int edit(Notice notice) {
		// TODO Auto-generated method stub
		return noticeDao.edit(notice);
	}

	/**
	 * 删除通知信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return noticeDao.delete(ids);
	}

	/**
	 * 分页条件查询通知列表
	 */
	@Override
	public List<Notice> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return noticeDao.findList(queryMap);
	}

	/**
	 * 查询通知总条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return noticeDao.getTotal(queryMap);
	}

	/**
	 * 根据id查询通知
	 */
	@Override
	public Notice findById(Long id) {
		// TODO Auto-generated method stub
		return noticeDao.findById(id);
	}

	@Override
	public List<Notice> findTop5ByCreateTime() {
		// TODO Auto-generated method stub
		return noticeDao.findTop5ByCreateTime();
	}

	
	

}
