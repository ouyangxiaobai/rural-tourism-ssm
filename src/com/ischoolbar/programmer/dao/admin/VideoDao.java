package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.Video;

/**
 * 视频类dao
 * @author llq
 *
 */
@Repository
public interface VideoDao {
	public Video findByTitle(String title); //根据标题查询视频
	public Video findById(@Param("id")Long id);//根据id查询视频
	public int add(Video video);//添加视频
	public int edit(Video video);//编辑视频
	public int delete(String ids);//删除视频
	public List<Video> findList(Map<String, Object> queryMap);//分页查询视频
	public int getTotal(Map<String, Object> queryMap);//查询视频总条数
	public List<Video> findByTid(@Param("tid")Long tid);//根据用户查询视频列表
}
