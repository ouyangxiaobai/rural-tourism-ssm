package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.VideoComment;

/**
 * 视频留言接口
 * @author llq
 *
 */
@Service
public interface VideoCommentService {
	public VideoComment findById(Long id);//根据id查询视频评论
	public int add(VideoComment videoComment);//添加视频评论
	public int delete(String ids);//删除视频评论
	public List<VideoComment> findList(Map<String, Object> queryMap);//分页查询视频评论
	public int getTotal(Map<String, Object> queryMap);//查询视频评论总条数
	public List<VideoComment> findByVid(Long vid);//根据视频id查询留言
	public List<VideoComment> findByTouristId(Long tid);//根据游客id查询留言信息

}
