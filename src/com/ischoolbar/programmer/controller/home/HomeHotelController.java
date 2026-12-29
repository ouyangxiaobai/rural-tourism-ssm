package com.ischoolbar.programmer.controller.home;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ischoolbar.programmer.entity.admin.Hotel;
import com.ischoolbar.programmer.entity.admin.HotelComment;
import com.ischoolbar.programmer.entity.admin.HotelReply;
import com.ischoolbar.programmer.entity.admin.Tourist;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.HotelCommentService;
import com.ischoolbar.programmer.service.admin.HotelPicturesService;
import com.ischoolbar.programmer.service.admin.HotelReplyService;
import com.ischoolbar.programmer.service.admin.HotelService;

/**
 * 前台酒店类控制器
 * @author llq
 *
 */
@Controller
@RequestMapping("/home/hotel")
public class HomeHotelController {
	
	
	@Autowired
	private HotelService hotelService;
	
	
	@Autowired
	private HotelPicturesService hotelPicturesService;
	
	@Autowired
	private HotelCommentService hotelCommentService;
	
	@Autowired
	private HotelReplyService hotelReplyService;

	/**
	 * 酒店列表
	 * @param modelAndView
	 * @return
	 */
	@GetMapping("/list")
	public String list(Model model,Hotel hotel,Page page
			) {
		if(page.getPage()<=0) {
			page.setPage(0);
		}
		page.setRows(15);
		model.addAttribute("page", page);
		Map<String,Object> queryMap = new HashMap<>();
		queryMap.put("name", hotel.getName());
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		queryMap.put("status", 0);
		model.addAttribute("hotelList", hotelService.findList(queryMap));
		model.addAttribute("total",hotelService.getTotal(queryMap));
		model.addAttribute("hotel",hotel);
		return "home/hotel/list";
	}
	
	
	/**
	 * 根据id查看酒店详情
	 * @param id
	 * @return
	 */
	@GetMapping("/details")
	public String details(@RequestParam(name="id")Long id,Model model) {
		Hotel findById = hotelService.findById(id);
		Map<String,Object> queryMap = new HashMap<>();
		queryMap.put("hid", id);
		model.addAttribute("hotel", findById);
		model.addAttribute("pictureList", hotelPicturesService.findList(queryMap));
		model.addAttribute("findTop5", hotelService.findTop5ByCreateTime());
		 List<HotelComment> findByHid = hotelCommentService.findByHid(findById.getId());
		model.addAttribute("commentList",findByHid);
		return "home/hotel/details";
	}
	
	
	
	/**
	 * 保存酒店留言
	 * @param comment
	 * @return
	 */
	@ResponseBody
	@PostMapping("/add_hotel_comment")
	public Map<String,Object> addHotelComment(HotelComment hotelComment,HttpServletRequest request)
	{
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(hotelComment.getContent())) {
			ret.put("msg", "请填写留言内容");
			return ret;
		}
		hotelComment.setCreateTime(new Date());
		hotelComment.setUpdateTime(new Date());
		hotelComment.setTid(tourist.getId());
		hotelComment.setStatus(0);
		if(hotelCommentService .add(hotelComment)<=0) {
			ret.put("msg", "留言失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "留言成功");
		return ret;
	}
	
	
	
	
	/**
	 * 酒店回复评论操作
	 * @param scenicReply
	 * @param request
	 * @return
	 */
	@ResponseBody
	@PostMapping("/hotel_reply_comment")
	public Map<String,Object> hotelReplyComment(HotelReply hotelReply,HttpServletRequest request){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(hotelReply.getContent())) {
			ret.put("msg", "请填写回复内容");
			return ret;
		}
		if(hotelReply.getCid()==null) {
			ret.put("msg", "请选择评论信息");
			return ret;
		}
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		hotelReply.setTid(tourist.getId());
		hotelReply.setCreateTime(new Date());
		if(hotelReplyService.add(hotelReply)<=0) {
			ret.put("msg", "回复评论失败,请联系管理员");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "回复评论成功");
		return ret ;
	}
	
}
