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

import com.ischoolbar.programmer.entity.admin.Notice;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.NoticeService;

/**
 * 通知管理控制器
 * @author llq
 *
 */
@RequestMapping("/admin/notice")
@Controller
public class NoticeController {
	@Autowired
	private NoticeService noticeService;

	
	/**
	 * 通知列表页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.GET)
	public ModelAndView list(ModelAndView model){
		model.setViewName("notice/list");
		return model;
	}
	
	/**
	 * 获取通知列表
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
		ret.put("rows", noticeService.findList(queryMap));
		ret.put("total", noticeService.getTotal(queryMap));
		return ret;
	}
	
	/**
	 * 添加通知
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> add(Notice notice){
		Map<String, String> ret = new HashMap<String, String>();
		if(notice == null){
			ret.put("type", "error");
			ret.put("msg", "请填写正确的通知信息！");
			return ret;
		}
		if(StringUtils.isEmpty(notice.getTitle())){
			ret.put("type", "error");
			ret.put("msg", "请填写通知名！");
			return ret;
		}
		if(StringUtils.isEmpty(notice.getDetails())){
			ret.put("type", "error");
			ret.put("msg", "请填写内容！");
			return ret;
		}
		if(StringUtils.isEmpty(notice.getPhoto())){
			ret.put("type", "error");
			ret.put("msg", "请上传图片！");
			return ret;
		}
		notice.setCreateTime(new Date());
		if(noticeService.add(notice) <= 0){
			ret.put("type", "error");
			ret.put("msg", "通知添加失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "通知添加成功！");
		return ret;
	}
	
	/**
	 * 编辑通知
	 * @param user
	 * @return
	 */
	@RequestMapping(value="/edit",method=RequestMethod.POST)
	@ResponseBody
	public Map<String, String> edit(Notice notice){
		Map<String, String> ret = new HashMap<String, String>();
		if(notice == null){
			ret.put("type", "error");
			ret.put("msg", "请填写正确的通知信息！");
			return ret;
		}
		if(StringUtils.isEmpty(notice.getTitle())){
			ret.put("type", "error");
			ret.put("msg", "请填写通知名！");
			return ret;
		}
		if(StringUtils.isEmpty(notice.getDetails())){
			ret.put("type", "error");
			ret.put("msg", "请填写内容！");
			return ret;
		}
		if(StringUtils.isEmpty(notice.getPhoto())){
			ret.put("type", "error");
			ret.put("msg", "请上传图片！");
			return ret;
		}
		
		if(noticeService.edit(notice) <= 0){
			ret.put("type", "error");
			ret.put("msg", "通知编辑失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "通知编辑成功！");
		return ret;
	}
	
	/**
	 * 批量删除通知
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
		if(noticeService.delete(ids) <= 0){
			ret.put("type", "error");
			ret.put("msg", "通知删除失败，请联系管理员！");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "通知删除成功！");
		return ret;
	}
	
	
	
}
