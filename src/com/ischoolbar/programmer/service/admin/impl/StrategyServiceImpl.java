package com.ischoolbar.programmer.service.admin.impl;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.StrategyDao;
import com.ischoolbar.programmer.entity.admin.Strategy;
import com.ischoolbar.programmer.service.admin.StrategyService;
/**
 * 景点攻略serviceimpl
 * @author llq
 *
 */
@Service
public class StrategyServiceImpl implements StrategyService {

	@Autowired
	private StrategyDao strategyDao;
	
	/**
	 * 根据标题查询景点攻略
	 */
	@Override
	public Strategy findByTitle(String title) {
		// TODO Auto-generated method stub
		return strategyDao.findByTitle(title);
	}

	/**
	 * 添加景点攻略操作
	 */
	@Override
	public int add(Strategy strategy) {
		// TODO Auto-generated method stub
		return strategyDao.add(strategy);
	}

	/**
	 * 编辑景点攻略操作
	 */
	@Override
	public int edit(Strategy strategy) {
		// TODO Auto-generated method stub
		strategy.setUpdateTime(new Date());
		return strategyDao.edit(strategy);
	}

	/**
	 * 删除景点攻略操作
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return strategyDao.delete(ids);
	}

	/**
	 * 分页查询景点攻略列表
	 */
	@Override
	public List<Strategy> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return strategyDao.findList(queryMap);
	}

	/**
	 * 查询景点攻略的条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return strategyDao.getTotal(queryMap);
	}

	

}
