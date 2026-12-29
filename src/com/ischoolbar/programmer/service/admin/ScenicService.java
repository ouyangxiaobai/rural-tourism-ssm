package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.Scenic;

/**
 * 风景接口
 * @author llq
 *
 */
@Service
public interface ScenicService {
	public Scenic findByTitle(String title); //根据标题查询景点
	public Scenic findById(@Param("id")Long id);//根据id查询景点
	public int add(Scenic scenic);//添加景点
	public int edit(Scenic scenic);//编辑景点
	public int delete(String ids);//删除景点
	public List<Scenic> findList(Map<String, Object> queryMap);//分页查询景点
	public int getTotal(Map<String, Object> queryMap);//查询景点总条数
	public List<Scenic> findTop5ByCreateTime();//根据创建时间查询景点
}
