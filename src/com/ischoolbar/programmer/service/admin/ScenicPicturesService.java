package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.ScenicPictures;

/**
 *景点相册service
 * @author llq
 *
 */
@Service
public interface ScenicPicturesService {
	public ScenicPictures findByTitle(String title);//根据标题查询景点相册
	public int add(ScenicPictures scenicPictures);//添加景点相册
	public int edit(ScenicPictures scenicPictures);//编辑景点相册
	public int delete(String ids);//删除景点相册
	public List<ScenicPictures> findList(Map<String, Object> queryMap);//根据条件分页查询景点相册
	public int getTotal(Map<String, Object> queryMap);//查询景点相册的条数
}
