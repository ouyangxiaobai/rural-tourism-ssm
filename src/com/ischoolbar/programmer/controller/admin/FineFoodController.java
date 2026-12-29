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

import com.ischoolbar.programmer.entity.admin.FineFood;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.FineFoodService;

/**
 * 美食管理控制器
 * @author llq
 *
 */
@RequestMapping("/admin/fine_food")
@Controller
public class FineFoodController {
	
	@Autowired
	private FineFoodService fineFoodService;
	
	/**
	 * 美食列表页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.GET)
	public ModelAndView list(ModelAndView model){
		model.setViewName("fine_food/list");
		return model;
	}
	
	/**
	 * 获取美食列表
	 * @param page
	 * @param content
	 * @param roleId
	 * @param sex
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, Object> getList(Page page,
			@RequestParam(name="name",required=false,defaultValue="") String name
			){
		Map<String, Object> ret = new HashMap<String, Object>();
		Map<String, Object> queryMap = new HashMap<String, Object>();
		queryMap.put("name", name);
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		ret.put("rows", fineFoodService.findList(queryMap));
		ret.put("total", fineFoodService.getTotal(queryMap));
		return ret;
	}
	
	/**
	 * 添加美食操作
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> add(FineFood fineFood){
		Map<String, String> ret = new HashMap<String, String>();
		ret.put("type", "error");
		if(fineFood == null){
			ret.put("msg", "请填写正确的美食信息！");
			return ret;
		}
		if(StringUtils.isEmpty(fineFood.getName())){
			ret.put("msg", "请填写美食名称！");
			return ret;
		}
		if(StringUtils.isEmpty(fineFood.getPhoto())){
			ret.put("msg", "请上传美食封面图！");
			return ret;
		}
		if(StringUtils.isEmpty(fineFood.getDetails())){
			ret.put("msg", "请填写美食详情！");
			return ret;
		}
		fineFood.setCreateTime(new Date());
		if(fineFoodService.add(fineFood) <= 0){
			ret.put("msg", "美食添加失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "美食添加成功！");
		return ret;
	}
	
	
	/**
	 * 美食编辑操作
	 * @param scenic
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Map<String,Object> edit(FineFood fineFood){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(fineFood==null) {
			ret.put("msg", "请填写美食信息");
			return ret;
		}
		if(fineFood.getId()==null) {
			ret.put("msg", "请选择要编辑的美食信息");
			return ret;
		}
		if(StringUtils.isEmpty(fineFood.getName())){
			ret.put("msg", "请填写美食名称！");
			return ret;
		}
		if(StringUtils.isEmpty(fineFood.getPhoto())){
			ret.put("msg", "请上传美食封面图！");
			return ret;
		}
		if(StringUtils.isEmpty(fineFood.getDetails())){
			ret.put("msg", "请填写美食详情！");
			return ret;
		}
		fineFood.setUpdateTime(new Date());
		if(fineFoodService.edit(fineFood)<=0) {
			ret.put("msg", "美食编辑失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "美食编辑成功");
		return ret;
	}
	
	
	
	/**
	 * 批量删除美食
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
		if(fineFoodService.delete(ids) <= 0){
			ret.put("type", "error");
			ret.put("msg", "美食删除失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "美食删除成功！");
		return ret;
	}
	
	
}
