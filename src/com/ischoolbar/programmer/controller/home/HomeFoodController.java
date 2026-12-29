package com.ischoolbar.programmer.controller.home;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ischoolbar.programmer.entity.admin.FineFood;
import com.ischoolbar.programmer.entity.admin.FoodComment;
import com.ischoolbar.programmer.entity.admin.FoodReply;
import com.ischoolbar.programmer.entity.admin.Tourist;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.FineFoodService;
import com.ischoolbar.programmer.service.admin.FoodCommentService;
import com.ischoolbar.programmer.service.admin.FoodPicturesService;
import com.ischoolbar.programmer.service.admin.FoodReplyService;

/**
 * 前台美食类控制器
 * @author llq
 *
 */
@Controller
@RequestMapping("/home/fine_food")
public class HomeFoodController {
	
	
	@Autowired
	private FineFoodService fineFoodsService;
	
	
	@Autowired
	private FoodPicturesService foodPicturesService;
	
	@Autowired
	private FoodCommentService foodCommentService;
	
	@Autowired
	private FoodReplyService foodReplyService;

	/**
	 * 美食列表
	 * @param modelAndView
	 * @return
	 */
	@GetMapping("/list")
	public String list(Model model,FineFood fineFood,Page page
			) {
		if(page.getPage()<=0) {
			page.setPage(0);
		}
		page.setRows(15);
		model.addAttribute("page", page);
		Map<String,Object> queryMap = new HashMap<>();
		queryMap.put("name", fineFood.getName());
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		queryMap.put("status", 0);
		model.addAttribute("foodList", fineFoodsService.findList(queryMap));
		model.addAttribute("total",fineFoodsService.getTotal(queryMap));
		model.addAttribute("fineFood",fineFood);
		return "home/fine_food/list";
	}
	
	
	/**
	 * 根据id查看美食详情
	 * @param id
	 * @return
	 */
	@GetMapping("/details")
	public String details(@RequestParam(name="id")Long id,Model model) {
		FineFood findById = fineFoodsService.findById(id);
		Map<String,Object> queryMap = new HashMap<>();
		queryMap.put("fid", id);
		model.addAttribute("fineFood", findById);
		model.addAttribute("pictureList", foodPicturesService.findList(queryMap));
		model.addAttribute("findTop5", fineFoodsService.findTop5ByCreateTime());
		List<FoodComment> findByFid = foodCommentService.findByFid(findById.getId());
			model.addAttribute("commentList",findByFid);
		return "home/fine_food/details";
	}
	
	
	
	/**
	 * 保存美食留言
	 * @param comment
	 * @return
	 */
	@ResponseBody
	@PostMapping("/add_food_comment")
	public Map<String,Object> addFoodComment(FoodComment foodComment,HttpServletRequest request)
	{
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(foodComment.getContent())) {
			ret.put("msg", "请填写留言内容");
			return ret;
		}
		foodComment.setCreateTime(new Date());
		foodComment.setUpdateTime(new Date());
		foodComment.setTid(tourist.getId());
		foodComment.setStatus(0);
		if(foodCommentService.add(foodComment)<=0) {
			ret.put("msg", "留言失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "留言成功");
		return ret;
	}
	
	
	
	
	/**
	 * 美食回复评论操作
	 * @param scenicReply
	 * @param request
	 * @return
	 */
	@ResponseBody
	@PostMapping("/food_reply_comment")
	public Map<String,Object> foodReplyComment(FoodReply foodReply,HttpServletRequest request){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(foodReply.getContent())) {
			ret.put("msg", "请填写回复内容");
			return ret;
		}
		if(StringUtils.isEmpty(foodReply.getCid())) {
			ret.put("msg", "请选择评论信息");
			return ret;
		}
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		foodReply.setTid(tourist.getId());
		foodReply.setCreateTime(new Date());
		if(foodReplyService.add(foodReply)<=0) {
			ret.put("msg", "回复评论失败,请联系管理员");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "回复评论成功");
		return ret ;
	}
	
}
