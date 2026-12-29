package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.HotelPicturesDao;
import com.ischoolbar.programmer.entity.admin.HotelPictures;
import com.ischoolbar.programmer.service.admin.HotelPicturesService;
/**
 * 酒店相册serviceimpl
 * @author llq
 *
 */
@Service
public class HotelPicturesServiceImpl implements HotelPicturesService {

	@Autowired
	private HotelPicturesDao hotelPicturesDao;
	
	/**
	 * 根据标题查询酒店相册
	 */
	@Override
	public HotelPictures findByTitle(String title) {
		// TODO Auto-generated method stub
		return hotelPicturesDao.findByTitle(title);
	}

	/**
	 * 添加酒店相册操作
	 */
	@Override
	public int add(HotelPictures foodPictures) {
		// TODO Auto-generated method stub
		return hotelPicturesDao.add(foodPictures);
	}

	/**
	 * 编辑酒店相册操作
	 */
	@Override
	public int edit(HotelPictures foodPictures) {
		// TODO Auto-generated method stub
		return hotelPicturesDao.edit(foodPictures);
	}

	/**
	 * 删除酒店相册操作
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return hotelPicturesDao.delete(ids);
	}

	/**
	 * 分页查询酒店相册列表
	 */
	@Override
	public List<HotelPictures> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return hotelPicturesDao.findList(queryMap);
	}

	/**
	 * 查询酒店相册的条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return hotelPicturesDao.getTotal(queryMap);
	}

	

}
