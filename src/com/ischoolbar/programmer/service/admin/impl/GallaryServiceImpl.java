package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.GallaryDao;
import com.ischoolbar.programmer.entity.admin.Gallary;
import com.ischoolbar.programmer.service.admin.GallaryService;
@Service
public class GallaryServiceImpl implements GallaryService {

	@Autowired
	private GallaryDao gallaryDao;

	/**
	 * 根据标题查询通知
	 */
	@Override
	public Gallary findByTitle(String title) {
		// TODO Auto-generated method stub
		return gallaryDao.findByTitle(title);
	}

	/**
	 * 添加通知信息
	 */
	@Override
	public int add(Gallary gallary) {
		// TODO Auto-generated method stub
		return gallaryDao.add(gallary);
	}

	/**
	 * 编辑通知信息
	 */
	@Override
	public int edit(Gallary gallary) {
		// TODO Auto-generated method stub
		return gallaryDao.edit(gallary);
	}

	/**
	 * 删除通知信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return gallaryDao.delete(ids);
	}

	/**
	 * 分页条件查询通知列表
	 */
	@Override
	public List<Gallary> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return gallaryDao.findList(queryMap);
	}

	/**
	 * 查询通知总条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return gallaryDao.getTotal(queryMap);
	}

	/**
	 * 根据id查询通知
	 */
	@Override
	public Gallary findById(Long id) {
		// TODO Auto-generated method stub
		return gallaryDao.findById(id);
	}

	@Override
	public List<Gallary> findAll() {
		// TODO Auto-generated method stub
		return gallaryDao.findAll();
	}



}
