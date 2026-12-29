package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.HotelPictures;

/**
 * 酒店相册dao
 * @author llq
 *
 */
@Repository
public interface HotelPicturesDao {
	public HotelPictures findByTitle(String title);//根据标题查询酒店相册
	public int add(HotelPictures hotelPictures);//添加酒店相册
	public int edit(HotelPictures hotelPictures);//编辑酒店相册
	public int delete(String ids);//删除酒店相册
	public List<HotelPictures> findList(Map<String, Object> queryMap);//根据条件分页查询酒店相册
	public int getTotal(Map<String, Object> queryMap);//查询酒店相册的条数
}
