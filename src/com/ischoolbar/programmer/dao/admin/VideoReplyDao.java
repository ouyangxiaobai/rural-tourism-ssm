package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.VideoReply;

/**
 * 视频留言回复类dao
 * @author llq
 *
 */
@Repository
public interface VideoReplyDao {
	public VideoReply findById(@Param("id")Long id);//根据id查询视频评论回复
	public int add(VideoReply videoReply);//添加视频评论回复
	public int edit(VideoReply videoReply);//编辑视频评论回复
	public int delete(String ids);//删除视频评论回复
	public List<VideoReply> findList(Map<String, Object> queryMap);//分页查询视频评论
	public int getTotal(Map<String, Object> queryMap);//查询视频评论总条数
	public List<VideoReply> findByCid(@Param("cid")Long cid);//根据留言id查询评论
}
