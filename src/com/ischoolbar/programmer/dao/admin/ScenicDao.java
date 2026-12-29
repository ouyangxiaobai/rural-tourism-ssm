package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.Scenic;

/**
 * 景点dao
 * @author llq
 *
 */
@Repository
public interface ScenicDao {
	public Scenic findByTitle(String title); //根据标题查询景点
	public Scenic findById(@Param("id")Long id);//根据id查询景点
	public int add(Scenic scenic);//添加景点
	public int edit(Scenic scenic);//编辑景点
	public int delete(String ids);//删除景点
	public List<Scenic> findList(Map<String, Object> queryMap);//分页查询景点
	public int getTotal(Map<String, Object> queryMap);//查询景点总条数
	public List<Scenic> findTop5ByCreateTime();//根据创建时间查询景点

}
