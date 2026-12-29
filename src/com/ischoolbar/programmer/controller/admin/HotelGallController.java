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

import com.ischoolbar.programmer.entity.admin.HotelPictures;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.HotelPicturesService;

/**
 * ¾ÆµêÍ¼Æ¬¹ÜÀí¿ØÖÆÆ÷
 * @author llq
 *
 */
@RequestMapping("/admin/hotel_gall")
@Controller
public class HotelGallController {
	
	@Autowired
	private HotelPicturesService hotelPicutresService;
	
	
	
	/**
	 * »ñÈ¡¾ÆµêÍ¼Æ¬ÁÐ±í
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
	,@RequestParam(name="hid",required=false)Long hid
			){
		page.setRows(9999);
		Map<String, Object> ret = new HashMap<String, Object>();
		Map<String, Object> queryMap = new HashMap<String, Object>();
		queryMap.put("title", title);
		queryMap.put("hid", hid);
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		ret.put("rows", hotelPicutresService.findList(queryMap));
		ret.put("total", hotelPicutresService.getTotal(queryMap));
		return ret;
	}
	
	/**
	 * Ìí¼Ó¾ÆµêÍ¼Æ¬²Ù×÷
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> add(HotelPictures hotelPictures){
		Map<String, String> ret = new HashMap<String, String>();
		ret.put("type", "error");
		if(hotelPictures == null){
			ret.put("msg", "ÇëÌîÐ´ÕýÈ·µÄ¾ÆµêÍ¼Æ¬ÐÅÏ¢£¡");
			return ret;
		}
		if(StringUtils.isEmpty(hotelPictures.getTitle())){
			ret.put("msg", "ÇëÌîÐ´¾ÆµêÍ¼Æ¬±êÌâ£¡");
			return ret;
		}
		if(StringUtils.isEmpty(hotelPictures.getPhoto())){
			ret.put("msg", "ÇëÉÏ´«Í¼Æ¬£¡");
			return ret;
		}
		if(StringUtils.isEmpty(hotelPictures.getHid())){
			ret.put("msg", "Î´ÕÒµ½¸Ã¾Æµê£¡");
			return ret;
		}
		hotelPictures.setCreateTime(new Date());
		if(hotelPicutresService.add(hotelPictures) <= 0){
			ret.put("msg", "¾ÆµêÍ¼Æ¬Ìí¼ÓÊ§°Ü£¬ÇëÁªÏµ¹ÜÀíÔ±£¡");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "¾ÆµêÍ¼Æ¬Ìí¼Ó³É¹¦£¡");
		return ret;
	}
	
	
	/**
	 * ¾ÆµêÍ¼Æ¬±à¼­²Ù×÷
	 * @param hotelPictures
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Map<String,Object> edit(HotelPictures hotelPictures){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(hotelPictures==null) {
			ret.put("msg", "ÇëÌîÐ´¾ÆµêÍ¼Æ¬ÐÅÏ¢");
			return ret;
		}
		if(hotelPictures.getId()==null) {
			ret.put("msg", "ÇëÑ¡ÔñÒª±à¼­µÄ¾ÆµêÍ¼Æ¬ÐÅÏ¢");
			return ret;
		}
		if(StringUtils.isEmpty(hotelPictures.getPhoto())){
			ret.put("msg", "ÇëÉÏ´«Í¼Æ¬£¡");
			return ret;
		}
		if(StringUtils.isEmpty(hotelPictures.getTitle())){
			ret.put("msg", "ÇëÌîÐ´¾ÆµêÍ¼Æ¬±êÌâ£¡");
			return ret;
		}
	
		if(StringUtils.isEmpty(hotelPictures.getHid())){
			ret.put("msg", "Î´ÕÒµ½¸Ã¾Æµê£¡");
			return ret;
		}
		if(hotelPicutresService.edit(hotelPictures)<=0) {
			ret.put("msg", "¾ÆµêÍ¼Æ¬±à¼­Ê§°Ü");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "¾ÆµêÍ¼Æ¬±à¼­³É¹¦");
		return ret;
	}
	
	
	
	/**
	 * ÅúÁ¿É¾³ý¾ÆµêÍ¼Æ¬
	 * @param ids
	 * @return
	 */
	@RequestMapping(value="/delete",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> delete(String ids){
		Map<String, String> ret = new HashMap<String, String>();
		if(StringUtils.isEmpty(ids)){
			ret.put("type", "error");
			ret.put("msg", "Ñ¡ÔñÒªÉ¾³ýµÄÊý¾Ý£¡");
			return ret;
		}
		if(ids.contains(",")){
			ids = ids.substring(0,ids.length()-1);
		}
		if(hotelPicutresService.delete(ids) <= 0){
			ret.put("type", "error");
			ret.put("msg", "¾ÆµêÍ¼Æ¬É¾³ýÊ§°Ü£¬ÇëÁªÏµ¹ÜÀíÔ±£¡");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "¾ÆµêÍ¼Æ¬É¾³ý³É¹¦£¡");
		return ret;
	}
	
	
}
