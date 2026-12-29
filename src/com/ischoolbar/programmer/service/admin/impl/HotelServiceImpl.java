package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.HotelDao;
import com.ischoolbar.programmer.entity.admin.Hotel;
import com.ischoolbar.programmer.service.admin.HotelService;
@Service
public class HotelServiceImpl implements HotelService {

	@Autowired
	private HotelDao hotelDao;

	/**
	 * 根据标题查询酒店
	 */
	@Override
	public Hotel findByName(String name) {
		// TODO Auto-generated method stub
		return hotelDao.findByName(name);
	}

	/**
	 * 添加酒店信息
	 */
	@Override
	public int add(Hotel hotel) {
		// TODO Auto-generated method stub
		return hotelDao.add(hotel);
	}

	/**
	 * 编辑酒店信息
	 */
	@Override
	public int edit(Hotel hotel) {
		// TODO Auto-generated method stub
		return hotelDao.edit(hotel);
	}

	/**
	 * 删除酒店信息
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return hotelDao.delete(ids);
	}

	/**
	 * 分页条件查询酒店列表
	 */
	@Override
	public List<Hotel> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return hotelDao.findList(queryMap);
	}

	/**
	 * 查询酒店总条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return hotelDao.getTotal(queryMap);
	}

	/**
	 * 根据id查询酒店
	 */
	@Override
	public Hotel findById(Long id) {
		// TODO Auto-generated method stub
		return hotelDao.findById(id);
	}

	@Override
	public List<Hotel> findTop5ByCreateTime() {
		// TODO Auto-generated method stub
		return hotelDao.findTop5ByCreateTime();
	}

	
	

}
