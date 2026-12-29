package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.FoodReply;

/**
 * 美食留言回复接口
 * @author llq
 *
 */
@Service
public interface FoodReplyService {
	public FoodReply findById(Long id);//根据id查询美食评论回复
	public int add(FoodReply foodReply);//添加美食评论回复
	public int edit(FoodReply foodReply);//编辑美食评论回复
	public int delete(String ids);//删除美食评论回复
	public List<FoodReply> findList(Map<String, Object> queryMap);//分页查询美食评论
	public int getTotal(Map<String, Object> queryMap);//查询美食评论总条数
	public List<FoodReply> findByCid(Long cid);//根据留言id查询评论
}
