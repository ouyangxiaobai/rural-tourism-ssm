package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.ScenicDao;
import com.ischoolbar.programmer.entity.admin.Scenic;
import com.ischoolbar.programmer.service.admin.ScenicService;
@Service
public class ScenicServiceImpl implements ScenicService {

	@Autowired
	private ScenicDao scenicDao;

	/**
	 * 根据标题查询景点
	 */
	@Override
	public Scenic findByTitle(String title) {
		// TODO Auto-generated method stub
		return scenicDao.findByTitle(title);
	}

	/**
	 * 添加景点信息
	 */
	@Override
	public int add(Scenic scenic) {
		// TODO Auto-generated method stub
		return scenicDao.add(scenic);
	}

	/**
	 * 编辑景点信息
	 */
	@Override
	public int edit(Scenic scenic) {
		// TODO Auto-generated method stub
		return scenicDao.edit(scenic);
	}

	/**
	 * 删除景点信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return scenicDao.delete(ids);
	}

	/**
	 * 分页条件查询景点列表
	 */
	@Override
	public List<Scenic> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return scenicDao.findList(queryMap);
	}

	/**
	 * 查询景点总条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return scenicDao.getTotal(queryMap);
	}

	/**
	 * 根据id查询景点
	 */
	@Override
	public Scenic findById(Long id) {
		// TODO Auto-generated method stub
		return scenicDao.findById(id);
	}

	@Override
	public List<Scenic> findTop5ByCreateTime() {
		// TODO Auto-generated method stub
		return scenicDao.findTop5ByCreateTime();
	}

	
	

}
