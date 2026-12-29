package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.FoodPicturesDao;
import com.ischoolbar.programmer.entity.admin.FoodPictures;
import com.ischoolbar.programmer.service.admin.FoodPicturesService;
/**
 * 美食相册serviceimpl
 * @author llq
 *
 */
@Service
public class FoodPicturesServiceImpl implements FoodPicturesService {

	@Autowired
	private FoodPicturesDao foodPicturesDao;
	
	/**
	 * 根据标题查询美食相册
	 */
	@Override
	public FoodPictures findByTitle(String title) {
		// TODO Auto-generated method stub
		return foodPicturesDao.findByTitle(title);
	}

	/**
	 * 添加美食相册操作
	 */
	@Override
	public int add(FoodPictures foodPictures) {
		// TODO Auto-generated method stub
		return foodPicturesDao.add(foodPictures);
	}

	/**
	 * 编辑美食相册操作
	 */
	@Override
	public int edit(FoodPictures foodPictures) {
		// TODO Auto-generated method stub
		return foodPicturesDao.edit(foodPictures);
	}

	/**
	 * 删除美食相册操作
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return foodPicturesDao.delete(ids);
	}

	/**
	 * 分页查询美食相册列表
	 */
	@Override
	public List<FoodPictures> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return foodPicturesDao.findList(queryMap);
	}

	/**
	 * 查询美食相册的条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return foodPicturesDao.getTotal(queryMap);
	}

	

}
