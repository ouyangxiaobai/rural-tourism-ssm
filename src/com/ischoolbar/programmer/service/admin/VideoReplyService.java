package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.VideoReply;

/**
 * 视频留言回复接口
 * @author llq
 *
 */
@Service
public interface VideoReplyService {
	public VideoReply findById(Long id);//根据id查询视频评论回复
	public int add(VideoReply videoReply);//添加视频评论回复
	public int edit(VideoReply videoReply);//编辑视频评论回复
	public int delete(String ids);//删除视频评论回复
	public List<VideoReply> findList(Map<String, Object> queryMap);//分页查询视频评论
	public int getTotal(Map<String, Object> queryMap);//查询视频评论总条数
	public List<VideoReply> findByCid(Long cid);//根据留言id查询评论
}
