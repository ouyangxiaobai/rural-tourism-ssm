package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.Video;

/**
 * 视频接口
 * @author llq
 *
 */
@Service
public interface VideoService {
	public Video findByTitle(String title); //根据标题查询视频
	public Video findById(Long id);//根据id查询视频
	public int add(Video video);//添加视频
	public int edit(Video video);//编辑视频
	public int delete(String ids);//删除视频
	public List<Video> findList(Map<String, Object> queryMap);//分页查询视频
	public int getTotal(Map<String, Object> queryMap);//查询视频总条数
	public List<Video> findByTid(Long tid);//根据用户查询视频列表

}
