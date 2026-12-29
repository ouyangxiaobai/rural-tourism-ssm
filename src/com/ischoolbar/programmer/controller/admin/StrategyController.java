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

import com.ischoolbar.programmer.entity.admin.Strategy;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.StrategyService;

/**
 * 景点攻略管理控制器
 * @author llq
 *
 */
@RequestMapping("/admin/strategy")
@Controller
public class StrategyController {
	
	@Autowired
	private StrategyService strategyService;
	
	
	
	/**
	 * 获取景点攻略列表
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
		page.setOffset(0);
		page.setRows(9999);
		Map<String, Object> ret = new HashMap<String, Object>();
		Map<String, Object> queryMap = new HashMap<String, Object>();
		queryMap.put("title", title);
		queryMap.put("sid", sid);
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		ret.put("rows", strategyService.findList(queryMap));
		ret.put("total", strategyService.getTotal(queryMap));
		return ret;
	}
	
	/**
	 * 添加景点攻略操作
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> add(Strategy strategy){
		Map<String, String> ret = new HashMap<String, String>();
		ret.put("type", "error");
		if(strategy == null){
			ret.put("msg", "请填写正确的景点攻略信息！");
			return ret;
		}
		if(StringUtils.isEmpty(strategy.getTitle())){
			ret.put("msg", "请填写景点攻略标题！");
			return ret;
		}
		if(StringUtils.isEmpty(strategy.getTimes())){
			ret.put("msg", "请填写时间！");
			return ret;
		}
		if(StringUtils.isEmpty(strategy.getContent())){
			ret.put("msg", "请填写景点攻略内容！");
			return ret;
		}
		if(StringUtils.isEmpty(strategy.getSid())){
			ret.put("msg", "未找到该景点！");
			return ret;
		}
		strategy.setCreateTime(new Date());
		if(strategyService.add(strategy) <= 0){
			ret.put("msg", "景点攻略添加失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "景点攻略添加成功！");
		return ret;
	}
	
	
	/**
	 * 景点攻略编辑操作
	 * @param scenic
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Map<String,Object> edit(Strategy strategy){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(strategy==null) {
			ret.put("msg", "请填写景点攻略信息");
			return ret;
		}
		if(strategy.getId()==null) {
			ret.put("msg", "请选择要编辑的景点攻略信息");
			return ret;
		}
		if(StringUtils.isEmpty(strategy.getTitle())){
			ret.put("msg", "请填写景点攻略标题！");
			return ret;
		}
		if(StringUtils.isEmpty(strategy.getTimes())){
			ret.put("msg", "请填写时间！");
			return ret;
		}
		if(StringUtils.isEmpty(strategy.getContent())){
			ret.put("msg", "请填写景点攻略内容！");
			return ret;
		}
		if(StringUtils.isEmpty(strategy.getSid())){
			ret.put("msg", "未找到该景点！");
			return ret;
		}
		if(strategyService.edit(strategy)<=0) {
			ret.put("msg", "景点攻略编辑失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "景点攻略编辑成功");
		return ret;
	}
	
	
	
	/**
	 * 批量删除景点攻略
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
		if(strategyService.delete(ids) <= 0){
			ret.put("type", "error");
			ret.put("msg", "景点攻略删除失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "景点攻略删除成功！");
		return ret;
	}
	
	
}
