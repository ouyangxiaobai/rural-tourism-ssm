package com.ischoolbar.programmer.service.admin.impl;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.dao.admin.ScenicPicturesDao;
import com.ischoolbar.programmer.entity.admin.ScenicPictures;
import com.ischoolbar.programmer.service.admin.ScenicPicturesService;
/**
 * 景点相册serviceimpl
 * @author llq
 *
 */
@Service
public class ScenicPicturesServiceImpl implements ScenicPicturesService {

	@Autowired
	private ScenicPicturesDao scenicPicturesDao;
	
	/**
	 * 根据标题查询景点相册
	 */
	@Override
	public ScenicPictures findByTitle(String title) {
		// TODO Auto-generated method stub
		return scenicPicturesDao.findByTitle(title);
	}

	/**
	 * 添加景点相册操作
	 */
	@Override
	public int add(ScenicPictures scenicPictures) {
		// TODO Auto-generated method stub
		return scenicPicturesDao.add(scenicPictures);
	}

	/**
	 * 编辑景点相册操作
	 */
	@Override
	public int edit(ScenicPictures scenicPictures) {
		// TODO Auto-generated method stub
		return scenicPicturesDao.edit(scenicPictures);
	}

	/**
	 * 删除景点相册操作
	 */
	@Override
	public int delete(String ids) {
		// TODO Auto-generated method stub
		return scenicPicturesDao.delete(ids);
	}

	/**
	 * 分页查询景点相册列表
	 */
	@Override
	public List<ScenicPictures> findList(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return scenicPicturesDao.findList(queryMap);
	}

	/**
	 * 查询景点相册的条数
	 */
	@Override
	public int getTotal(Map<String, Object> queryMap) {
		// TODO Auto-generated method stub
		return scenicPicturesDao.getTotal(queryMap);
	}

	

}
