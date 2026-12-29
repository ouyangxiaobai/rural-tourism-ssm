package com.ischoolbar.programmer.controller.admin;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.ischoolbar.programmer.entity.admin.Gallary;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.GallaryService;

/**
 * 照片管理控制器
 * @author llq
 *
 */
@RequestMapping("/admin/gallary")
@Controller
public class GallaryController {
	@Autowired
	private GallaryService gallaryService;

	
	/**
	 * 照片列表页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.GET)
	public ModelAndView list(ModelAndView model){
		model.setViewName("gallary/list");
		return model;
	}
	
	/**
	 * 获取照片列表
	 * @param page
	 * @param username
	 * @param roleId
	 * @param sex
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, Object> getList(Page page,
			@RequestParam(name="title",required=false,defaultValue="") String title
			){
		Map<String, Object> ret = new HashMap<String, Object>();
		Map<String, Object> queryMap = new HashMap<String, Object>();
		queryMap.put("title", title);
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		ret.put("rows", gallaryService.findList(queryMap));
		ret.put("total", gallaryService.getTotal(queryMap));
		return ret;
	}
	
	/**
	 * 添加照片
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> add(Gallary gallary){
		Map<String, String> ret = new HashMap<String, String>();
		if(gallary == null){
			ret.put("type", "error");
			ret.put("msg", "请填写正确的照片信息！");
			return ret;
		}
		if(StringUtils.isEmpty(gallary.getTitle())){
			ret.put("type", "error");
			ret.put("msg", "请填写照片标题！");
			return ret;
		}

		if(StringUtils.isEmpty(gallary.getPhoto())){
			ret.put("type", "error");
			ret.put("msg", "请上传图片！");
			return ret;
		}
		gallary.setCreateTime(new Date());
		if(gallaryService.add(gallary) <= 0){
			ret.put("type", "error");
			ret.put("msg", "照片添加失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "照片添加成功！");
		return ret;
	}
	
	/**
	 * 编辑照片
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/edit",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> edit(Gallary gallary){
		Map<String, String> ret = new HashMap<String, String>();
		if(gallary == null){
			ret.put("type", "error");
			ret.put("msg", "请填写正确的照片信息！");
			return ret;
		}
		if(StringUtils.isEmpty(gallary.getTitle())){
			ret.put("type", "error");
			ret.put("msg", "请填写照片标题！");
			return ret;
		}
		
		if(StringUtils.isEmpty(gallary.getPhoto())){
			ret.put("type", "error");
			ret.put("msg", "请上传图片！");
			return ret;
		}
		
		if(gallaryService.edit(gallary) <= 0){
			ret.put("type", "error");
			ret.put("msg", "照片编辑失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "照片编辑成功！");
		return ret;
	}
	
	/**
	 * 批量删除照片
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
		if(gallaryService.delete(ids) <= 0){
			ret.put("type", "error");
			ret.put("msg", "照片删除失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "照片删除成功！");
		return ret;
	}
	
	
	
}
