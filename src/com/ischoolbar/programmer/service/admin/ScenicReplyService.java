package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.ScenicReply;

/**
 * 风景留言回复接口
 * @author llq
 *
 */
@Service
public interface ScenicReplyService {
	public ScenicReply findById(Long id);//根据id查询风景评论回复
	public int add(ScenicReply scenicReply);//添加风景评论回复
	public int edit(ScenicReply scenicReply);//编辑风景评论回复
	public int delete(String ids);//删除风景评论回复
	public List<ScenicReply> findList(Map<String, Object> queryMap);//分页查询风景评论
	public int getTotal(Map<String, Object> queryMap);//查询风景评论总条数
	public List<ScenicReply> findByCid(Long cid);//根据留言id查询评论
}
