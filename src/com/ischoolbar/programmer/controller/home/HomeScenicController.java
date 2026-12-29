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

import com.ischoolbar.programmer.entity.admin.Comment;
import com.ischoolbar.programmer.entity.admin.Scenic;
import com.ischoolbar.programmer.entity.admin.ScenicReply;
import com.ischoolbar.programmer.entity.admin.Tourist;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.CommentService;
import com.ischoolbar.programmer.service.admin.ScenicPicturesService;
import com.ischoolbar.programmer.service.admin.ScenicReplyService;
import com.ischoolbar.programmer.service.admin.ScenicService;
import com.ischoolbar.programmer.service.admin.StrategyService;

/**
 * 前台景点风光类控制器
 * @author llq
 *
 */
@Controller
@RequestMapping("/home/scenic")
public class HomeScenicController {
	
	
	@Autowired
	private ScenicService scenicService;
	
	@Autowired
	private StrategyService strategyService;
	
	@Autowired
	private ScenicPicturesService scenicPicturesService;
	
	@Autowired
	private CommentService commentService;
	
	@Autowired
	private ScenicReplyService scenicReplyService;

	/**
	 * 景点列表
	 * @param modelAndView
	 * @return
	 */
	@GetMapping("/list")
	public String list(Model model,Scenic scenic,Page page
			,@RequestParam(name="min",defaultValue="20",required=false)int min,
			@RequestParam(name="max",defaultValue="10000",required=false)int max
			) {
		if(page.getPage()<=0) {
			page.setPage(0);
		}
		page.setRows(15);
		model.addAttribute("page", page);
		Map<String,Object> queryMap = new HashMap<>();
		queryMap.put("title", scenic.getTitle());
		queryMap.put("min", min);
		queryMap.put("max", max);
		queryMap.put("days", scenic.getDays());
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		model.addAttribute("scenicList", scenicService.findList(queryMap));
		model.addAttribute("total",scenicService.getTotal(queryMap));
		model.addAttribute("scenic",scenic);
		return "home/scenic/list";
	}
	
	
	/**
	 * 根据id查看景点详情
	 * @param id
	 * @return
	 */
	@GetMapping("/details")
	public String details(@RequestParam(name="id")Long id,Model model) {
		Scenic findById = scenicService.findById(id);
		Map<String,Object> queryMap = new HashMap<>();
		queryMap.put("sid", id);
		model.addAttribute("scenic", findById);
		model.addAttribute("scenicList",scenicService.findTop5ByCreateTime());
		model.addAttribute("strategyList",strategyService.findList(queryMap));
		model.addAttribute("pictureList", scenicPicturesService.findList(queryMap));
		 List<Comment> commentList = commentService.findBySid(findById.getId());
		model.addAttribute("commentList",commentList);
		return "home/scenic/details";
	}
	
	/**
	 * 保存景点留言
	 * @param comment
	 * @return
	 */
	@ResponseBody
	@PostMapping("/add_scenic_comment")
	public Map<String,Object> addScenicComment(Comment comment,HttpServletRequest request)
	{
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(comment.getContent())) {
			ret.put("msg", "请填写留言内容");
			return ret;
		}
		comment.setCreateTime(new Date());
		comment.setUpdateTime(new Date());
		comment.setTid(tourist.getId());
		comment.setStatus(0);
		if(commentService.add(comment)<=0) {
			ret.put("msg", "留言失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "留言成功");
		return ret;
	}
	
	/**
	 * 景点回复评论操作
	 * @param scenicReply
	 * @param request
	 * @return
	 */
	@ResponseBody
	@PostMapping("/reply_comment")
	public Map<String,Object> replyComment(ScenicReply scenicReply,HttpServletRequest request){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(scenicReply.getContent())) {
			ret.put("msg", "请填写回复内容");
			return ret;
		}
		if(StringUtils.isEmpty(scenicReply.getCid())) {
			ret.put("msg", "请选择评论信息");
			return ret;
		}
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		scenicReply.setTid(tourist.getId());
		scenicReply.setCreateTime(new Date());
		if(scenicReplyService.add(scenicReply)<=0) {
			ret.put("msg", "回复评论失败,请联系管理员");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "回复评论成功");
		return ret ;
	}
	
	
	
}
