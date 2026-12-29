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
import org.springframework.web.servlet.ModelAndView;

import com.ischoolbar.programmer.entity.admin.Scenic;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.ScenicService;

/**
 * 景点管理控制器
 * @author llq
 *
 */
@RequestMapping("/admin/scenic")
@Controller
public class ScenicController {
	
	@Autowired
	private ScenicService scenicService;
	
	/**
	 * 景点列表页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.GET)
	public ModelAndView list(ModelAndView model){
		model.setViewName("scenic/list");
		return model;
	}
	
	/**
	 * 获取景点列表
	 * @param page
	 * @param content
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
		ret.put("rows", scenicService.findList(queryMap));
		ret.put("total", scenicService.getTotal(queryMap));
		return ret;
	}
	
	/**
	 * 添加景点操作
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> add(Scenic scenic){
		Map<String, String> ret = new HashMap<String, String>();
		ret.put("type", "error");
		if(scenic == null){
			ret.put("msg", "请填写正确的景点信息！");
			return ret;
		}
		if(StringUtils.isEmpty(scenic.getTitle())){
			ret.put("msg", "请填写景点标题！");
			return ret;
		}
		if(StringUtils.isEmpty(scenic.getPhoto())){
			ret.put("msg", "请上传景点封面图！");
			return ret;
		}
		if(StringUtils.isEmpty(scenic.getDetails())){
			ret.put("msg", "请填写景点详情！");
			return ret;
		}
		scenic.setCreateTime(new Date());
		if(scenicService.add(scenic) <= 0){
			ret.put("msg", "景点添加失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "景点添加成功！");
		return ret;
	}
	
	
	/**
	 * 景点编辑操作
	 * @param scenic
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Map<String,Object> edit(Scenic scenic){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(scenic==null) {
			ret.put("msg", "请填写景点信息");
			return ret;
		}
		if(scenic.getId()==null) {
			ret.put("msg", "请选择要编辑的景点信息");
			return ret;
		}
		if(StringUtils.isEmpty(scenic.getTitle())){
			ret.put("msg", "请填写景点标题！");
			return ret;
		}
		if(StringUtils.isEmpty(scenic.getPhoto())){
			ret.put("msg", "请上传景点封面图！");
			return ret;
		}
		if(StringUtils.isEmpty(scenic.getDetails())){
			ret.put("msg", "请填写景点详情！");
			return ret;
		}
		scenic.setUpdateTime(new Date());
		if(scenicService.edit(scenic)<=0) {
			ret.put("msg", "景点编辑失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "景点编辑成功");
		return ret;
	}
	
	
	
	/**
	 * 批量删除景点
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
		if(scenicService.delete(ids) <= 0){
			ret.put("type", "error");
			ret.put("msg", "景点删除失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "景点删除成功！");
		return ret;
	}
	
	
}
