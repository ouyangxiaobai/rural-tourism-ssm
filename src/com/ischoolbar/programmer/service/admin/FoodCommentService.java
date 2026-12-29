package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.FoodComment;

/**
 * 美食评论接口
 * @author llq
 *
 */
@Service
public interface FoodCommentService {
	public FoodComment findById(Long id);//根据id查询美食评论
	public int add(FoodComment comment);//添加美食评论
	public int delete(String ids);//删除美食评论
	public List<FoodComment> findList(Map<String, Object> queryMap);//分页查询美食评论
	public int getTotal(Map<String, Object> queryMap);//查询美食评论总条数
	public List<FoodComment> findByFid(Long fid);//根据美食id查询留言
	public List<FoodComment> findByTouristId(Long tid);//根据游客id查询留言信息

}
