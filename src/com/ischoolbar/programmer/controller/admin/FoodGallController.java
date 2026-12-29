package com.ischoolbar.programmer.controller.admin;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ischoolbar.programmer.entity.admin.FoodPictures;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.FoodPicturesService;

/**
 * 美食图片管理控制器
 * @author llq
 *
 */
@RequestMapping("/admin/food_gall")
@Controller
public class FoodGallController {
	
	@Autowired
	private FoodPicturesService foodPicturesService;
	
	
	
	/**
	 * 获取美食图片列表
	 * @param page
	 * @param content
	 * @param roleId
	 * @param sex
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, Object> getList(Page page,
			@RequestParam(name="title",required=false,defaultValue="")
	String title
	,@RequestParam(name="fid",required=false)Long fid
			){
		page.setRows(9999);
		Map<String, Object> ret = new HashMap<String, Object>();
		Map<String, Object> queryMap = new HashMap<String, Object>();
		queryMap.put("title", title);
		queryMap.put("fid", fid);
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		ret.put("rows", foodPicturesService.findList(queryMap));
		ret.put("total", foodPicturesService.getTotal(queryMap));
		return ret;
	}
	
	/**
	 * 添加美食图片操作
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> add(FoodPictures foodPictures){
		Map<String, String> ret = new HashMap<String, String>();
		ret.put("type", "error");
		if(foodPictures == null){
			ret.put("msg", "请填写正确的美食图片信息！");
			return ret;
		}
		if(StringUtils.isEmpty(foodPictures.getTitle())){
			ret.put("msg", "请填写美食图片标题！");
			return ret;
		}
		if(StringUtils.isEmpty(foodPictures.getPhoto())){
			ret.put("msg", "请上传图片！");
			return ret;
		}
		if(StringUtils.isEmpty(foodPictures.getFid())){
			ret.put("msg", "未找到该美食！");
			return ret;
		}
		foodPictures.setCreateTime(new Date());
		if(foodPicturesService.add(foodPictures) <= 0){
			ret.put("msg", "美食图片添加失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "美食图片添加成功！");
		return ret;
	}
	
	
	/**
	 * 美食图片编辑操作
	 * @param scenic
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Map<String,Object> edit(FoodPictures foodPictures){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(foodPictures==null) {
			ret.put("msg", "请填写美食图片信息");
			return ret;
		}
		if(foodPictures.getId()==null) {
			ret.put("msg", "请选择要编辑的美食图片信息");
			return ret;
		}
		if(StringUtils.isEmpty(foodPictures.getPhoto())){
			ret.put("msg", "请上传图片！");
			return ret;
		}
		if(StringUtils.isEmpty(foodPictures.getTitle())){
			ret.put("msg", "请填写美食图片标题！");
			return ret;
		}
	
		if(StringUtils.isEmpty(foodPictures.getFid())){
			ret.put("msg", "未找到该美食！");
			return ret;
		}
		if(foodPicturesService.edit(foodPictures)<=0) {
			ret.put("msg", "美食图片编辑失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "美食图片编辑成功");
		return ret;
	}
	
	
	
	/**
	 * 批量删除美食图片
	 * @param ids
	 * @return
	 */
	@RequestMapping(value="/delete",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> delete(String ids){
		Map<String, String> ret = new HashMap<String, String>();
		if(StringUtils.isEmpty(ids)){
			ret.put("type", "error");
			ret.put("msg", "选择要删除的数据！");
			return ret;
		}
		if(ids.contains(",")){
			ids = ids.substring(0,ids.length()-1);
		}
		if(foodPicturesService.delete(ids) <= 0){
			ret.put("type", "error");
			ret.put("msg", "美食图片删除失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "美食图片删除成功！");
		return ret;
	}
	
	
}
