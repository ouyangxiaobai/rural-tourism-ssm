package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.FoodPictures;

/**
 *美食相册service
 * @author llq
 *
 */
@Service
public interface FoodPicturesService {
	public FoodPictures findByTitle(String title);//根据标题查询美食相册
	public int add(FoodPictures foodPictures);//添加美食相册
	public int edit(FoodPictures foodPictures);//编辑美食相册
	public int delete(String ids);//删除美食相册
	public List<FoodPictures> findList(Map<String, Object> queryMap);//根据条件分页查询美食相册
	public int getTotal(Map<String, Object> queryMap);//查询美食相册的条数
}
