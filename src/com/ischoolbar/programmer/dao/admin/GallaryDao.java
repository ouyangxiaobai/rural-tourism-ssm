package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.Gallary;

/**
 * 照片库类dao
 * @author llq
 *
 */
@Repository
public interface GallaryDao {
	public Gallary findByTitle(String title); //根据标题查询照片
	public Gallary findById(@Param("id")Long id);//根据id查询照片
	public int add(Gallary gallary);//添加照片
	public int edit(Gallary gallary);//编辑照片
	public int delete(String ids);//删除照片
	public List<Gallary> findList(Map<String, Object> queryMap);//分页查询照片
	public int getTotal(Map<String, Object> queryMap);//查询照片总条数
	public List<Gallary> findAll();//查询所有的照片
}
