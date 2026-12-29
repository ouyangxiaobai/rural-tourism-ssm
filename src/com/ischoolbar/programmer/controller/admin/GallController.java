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

import com.ischoolbar.programmer.entity.admin.ScenicPictures;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.ScenicPicturesService;

/**
 * 景点图片管理控制器
 * @author llq
 *
 */
@RequestMapping("/admin/gall")
@Controller
public class GallController {
	
	@Autowired
	private ScenicPicturesService scenicPicturesService;
	
	
	
	/**
	 * 获取景点图片列表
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
	,@RequestParam(name="sid",required=false)Long sid
			){
		page.setRows(9999);
		Map<String, Object> ret = new HashMap<String, Object>();
		Map<String, Object> queryMap = new HashMap<String, Object>();
		queryMap.put("title", title);
		queryMap.put("sid", sid);
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		ret.put("rows", scenicPicturesService.findList(queryMap));
		ret.put("total", scenicPicturesService.getTotal(queryMap));
		return ret;
	}
	
	/**
	 * 添加景点图片操作
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> add(ScenicPictures scenicPictures){
		Map<String, String> ret = new HashMap<String, String>();
		ret.put("type", "error");
		if(scenicPictures == null){
			ret.put("msg", "请填写正确的景点图片信息！");
			return ret;
		}
		if(StringUtils.isEmpty(scenicPictures.getTitle())){
			ret.put("msg", "请填写景点图片标题！");
			return ret;
		}
		if(StringUtils.isEmpty(scenicPictures.getPhoto())){
			ret.put("msg", "请上传图片！");
			return ret;
		}
		if(StringUtils.isEmpty(scenicPictures.getSid())){
			ret.put("msg", "未找到该景点！");
			return ret;
		}
		scenicPictures.setCreateTime(new Date());
		if(scenicPicturesService.add(scenicPictures) <= 0){
			ret.put("msg", "景点图片添加失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "景点图片添加成功！");
		return ret;
	}
	
	
	/**
	 * 景点图片编辑操作
	 * @param scenic
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Map<String,Object> edit(ScenicPictures scenicPictures){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(scenicPictures==null) {
			ret.put("msg", "请填写景点图片信息");
			return ret;
		}
		if(scenicPictures.getId()==null) {
			ret.put("msg", "请选择要编辑的景点图片信息");
			return ret;
		}
		if(StringUtils.isEmpty(scenicPictures.getPhoto())){
			ret.put("msg", "请上传图片！");
			return ret;
		}
		if(StringUtils.isEmpty(scenicPictures.getTitle())){
			ret.put("msg", "请填写景点图片标题！");
			return ret;
		}
	
		if(StringUtils.isEmpty(scenicPictures.getSid())){
			ret.put("msg", "未找到该景点！");
			return ret;
		}
		if(scenicPicturesService.edit(scenicPictures)<=0) {
			ret.put("msg", "景点图片编辑失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "景点图片编辑成功");
		return ret;
	}
	
	
	
	/**
	 * 批量删除景点图片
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
		if(scenicPicturesService.delete(ids) <= 0){
			ret.put("type", "error");
			ret.put("msg", "景点图片删除失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "景点图片删除成功！");
		return ret;
	}
	
	
}
