package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.FineFoodDao;
import com.ischoolbar.programmer.entity.admin.FineFood;
import com.ischoolbar.programmer.service.admin.FineFoodService;
@Service
public class FineFoodServiceImpl implements FineFoodService {

	@Autowired
	private FineFoodDao fineFoodDao;

	/**
	 * 根据标题查询美食
	 */
	@Override
	public FineFood findByName(String name) {
		// TODO Auto-generated method stub
		return fineFoodDao.findByName(name);
	}

	/**
	 * 添加美食信息
	 */
	@Override
	public int add(FineFood fineFood) {
		// TODO Auto-generated method stub
		return fineFoodDao.add(fineFood);
	}

	/**
	 * 编辑美食信息
	 */
	@Override
	public int edit(FineFood fineFood) {
		// TODO Auto-generated method stub
		return fineFoodDao.edit(fineFood);
	}

	/**
	 * 删除美食信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return fineFoodDao.delete(ids);
	}

	/**
	 * 分页条件查询美食列表
	 */
	@Override
	public List<FineFood> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return fineFoodDao.findList(queryMap);
	}

	/**
	 * 查询美食总条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return fineFoodDao.getTotal(queryMap);
	}

	/**
	 * 根据id查询美食
	 */
	@Override
	public FineFood findById(Long id) {
		// TODO Auto-generated method stub
		return fineFoodDao.findById(id);
	}

	@Override
	public List<FineFood> findTop5ByCreateTime() {
		// TODO Auto-generated method stub
		return fineFoodDao.findTop5ByCreateTime();
	}

	
	

}
