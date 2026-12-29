package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.VideoComment;

/**
 * 视频留言评论类dao
 * @author llq
 *
 */
@Repository
public interface VideoCommentDao {
	public VideoComment findById(@Param("id")Long id);//根据id查询视频评论
	public int add(VideoComment videoComment);//添加视频评论
	public int delete(String ids);//删除视频评论
	public List<VideoComment> findList(Map<String, Object> queryMap);//分页查询视频评论
	public int getTotal(Map<String, Object> queryMap);//查询视频评论总条数
	public List<VideoComment> findByVid(@Param("vid")Long vid);//根据视频id查询留言
	public List<VideoComment> findByTouristId(@Param("tid")Long tid);//根据游客id查询留言信息
}
