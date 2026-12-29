package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.Strategy;

/**
 *景点攻略service
 * @author llq
 *
 */
@Service
public interface StrategyService {
	public Strategy findByTitle(String title);//根据标题查询景点攻略
	public int add(Strategy strategy);//添加景点攻略
	public int edit(Strategy strategy);//编辑景点攻略
	public int delete(String ids);//删除景点攻略
	public List<Strategy> findList(Map<String, Object> queryMap);//根据条件分页查询景点攻略
	public int getTotal(Map<String, Object> queryMap);//查询景点攻略的条数
}
