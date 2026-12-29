package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.ScenicReply;

/**
 * 风景留言回复类dao
 * @author llq
 *
 */
@Repository
public interface ScenicReplyDao {
	public ScenicReply findById(@Param("id")Long id);//根据id查询风景评论回复
	public int add(ScenicReply scenicReply);//添加风景评论回复
	public int edit(ScenicReply scenicReply);//编辑风景评论回复
	public int delete(String ids);//删除风景评论回复
	public List<ScenicReply> findList(Map<String, Object> queryMap);//分页查询风景评论
	public int getTotal(Map<String, Object> queryMap);//查询风景评论总条数
	public List<ScenicReply> findByCid(@Param("cid")Long cid);//根据留言id查询评论
}
