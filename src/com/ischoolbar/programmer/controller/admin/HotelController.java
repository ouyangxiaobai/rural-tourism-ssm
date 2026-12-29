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

import com.ischoolbar.programmer.entity.admin.Hotel;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.HotelService;

/**
 * 酒店管理控制器
 * @author llq
 *
 */
@RequestMapping("/admin/hotel")
@Controller
public class HotelController {
	
	@Autowired
	private HotelService hotelService;
	
	/**
	 * 酒店列表页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.GET)
	public ModelAndView list(ModelAndView model){
		model.setViewName("hotel/list");
		return model;
	}
	
	/**
	 * 获取酒店列表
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
		ret.put("rows", hotelService.findList(queryMap));
		ret.put("total", hotelService.getTotal(queryMap));
		return ret;
	}
	
	/**
	 * 添加酒店操作
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> add(Hotel hotel){
		Map<String, String> ret = new HashMap<String, String>();
		ret.put("type", "error");
		if(hotel == null){
			ret.put("msg", "请填写正确的酒店信息！");
			return ret;
		}
		if(StringUtils.isEmpty(hotel.getName())){
			ret.put("msg", "请填写酒店名称！");
			return ret;
		}
		if(StringUtils.isEmpty(hotel.getPhoto())){
			ret.put("msg", "请上传酒店封面图！");
			return ret;
		}
		if(StringUtils.isEmpty(hotel.getDetails())){
			ret.put("msg", "请填写酒店详情！");
			return ret;
		}
		hotel.setCreateTime(new Date());
		if(hotelService.add(hotel) <= 0){
			ret.put("msg", "酒店添加失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "酒店添加成功！");
		return ret;
	}
	
	
	/**
	 * 酒店编辑操作
	 * @param scenic
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Map<String,Object> edit(Hotel hotel){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(hotel==null) {
			ret.put("msg", "请填写酒店信息");
			return ret;
		}
		if(hotel.getId()==null) {
			ret.put("msg", "请选择要编辑的酒店信息");
			return ret;
		}
		if(StringUtils.isEmpty(hotel.getName())){
			ret.put("msg", "请填写酒店名称！");
			return ret;
		}
		if(StringUtils.isEmpty(hotel.getPhoto())){
			ret.put("msg", "请上传酒店封面图！");
			return ret;
		}
		if(StringUtils.isEmpty(hotel.getDetails())){
			ret.put("msg", "请填写酒店详情！");
			return ret;
		}
		hotel.setUpdateTime(new Date());
		if(hotelService.edit(hotel)<=0) {
			ret.put("msg", "酒店编辑失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "酒店编辑成功");
		return ret;
	}
	
	
	
	/**
	 * 批量删除酒店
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
		if(hotelService.delete(ids) <= 0){
			ret.put("type", "error");
			ret.put("msg", "酒店删除失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "酒店删除成功！");
		return ret;
	}
	
	
}
