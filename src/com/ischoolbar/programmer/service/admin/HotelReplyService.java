package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.HotelReply;

/**
 * 酒店留言回复接口
 * @author llq
 *
 */
@Service
public interface HotelReplyService {
	public HotelReply findById(Long id);//根据id查询酒店评论回复
	public int add(HotelReply hotelReply);//添加酒店评论回复
	public int edit(HotelReply hotelReply);//编辑酒店评论回复
	public int delete(String ids);//删除酒店评论回复
	public List<HotelReply> findList(Map<String, Object> queryMap);//分页查询酒店评论
	public int getTotal(Map<String, Object> queryMap);//查询酒店评论总条数
	public List<HotelReply> findByCid(Long cid);//根据留言id查询评论
}
