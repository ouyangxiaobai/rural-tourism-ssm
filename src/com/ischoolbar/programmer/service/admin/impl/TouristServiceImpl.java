package com.ischoolbar.programmer.service.admin.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.TouristDao;
import com.ischoolbar.programmer.entity.admin.Tourist;
import com.ischoolbar.programmer.service.admin.TouristService;
/**
 * 游客用户serviceimpl
 * @author llq
 *
 */
@Service
public class TouristServiceImpl implements TouristService {

	@Autowired
	private TouristDao touristDao;

	/**
	 * 根据名称查询用户信息
	 */
	@Override
	public Tourist findByName(String name) {
		// TODO Auto-generated method stub
		return touristDao.findByName(name);
	}

	/**
	 * 添加用户信息
	 */
	@Override
	public int add(Tourist tourist) {
		// TODO Auto-generated method stub
		tourist.setCreateTime(new Date());
		return touristDao.add(tourist);
	}

	/**
	 * 编辑用户信息
	 */
	@Override
	public int edit(Tourist tourist) {
		// TODO Auto-generated method stub
		tourist.setUpdateTime(new Date());
		return touristDao.edit(tourist);
	}

	/**
	 * 修改用户密码
	 */
	@Override
	public int editPassword(Tourist tourist) {
		// TODO Auto-generated method stub
		return touristDao.editPassword(tourist);
	}

	/**
	 * 删除用户信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return touristDao.delete(ids);
	}

	/**
	 * 分页查询用户信息列表
	 */
	@Override
	public List<Tourist> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return touristDao.findList(queryMap);
	}

	/**
	 * 查询用户信息数量
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return touristDao.getTotal(queryMap);
	}

	@Override
	public Tourist findByPhone(String phone) {
		// TODO Auto-generated method stub
		return touristDao.findByPhone(phone);
	}
	
	
	
}
