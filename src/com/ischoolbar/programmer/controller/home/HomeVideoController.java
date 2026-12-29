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
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ischoolbar.programmer.entity.admin.Tourist;
import com.ischoolbar.programmer.entity.admin.Video;
import com.ischoolbar.programmer.entity.admin.VideoComment;
import com.ischoolbar.programmer.entity.admin.VideoReply;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.VideoCommentService;
import com.ischoolbar.programmer.service.admin.VideoReplyService;
import com.ischoolbar.programmer.service.admin.VideoService;

/**
 * 前台视频类控制器
 * @author llq
 *
 */
@Controller
@RequestMapping("/home/video")
public class HomeVideoController {
	

	@Autowired
	private VideoService videoService;
	
	@Autowired
	private VideoCommentService videoCommentService;
	
	@Autowired
	private VideoReplyService videoReplyService;
	
	/**
	 *视频列表
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.GET)
	public String welcome(Model model,Page page){
		page.setRows(5);
		Map<String, Object> queryMap = new HashMap<>();
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		model.addAttribute("page", page);
		model.addAttribute("videoList", videoService.findList(queryMap));
		model.addAttribute("total", videoService.getTotal(queryMap));
		return "home/video/list";
	}
	
	/**
	 * 视频详情页面
	 * @param id
	 * @param model
	 * @return
	 */
	@GetMapping("/details")
	public String details(@RequestParam(name="id")Long id,Model model) {
		Video findById = videoService.findById(id);
		model.addAttribute("video", findById);
		List<VideoComment> findByVid = videoCommentService.findByVid(id);
		model.addAttribute("videoCommentList",findByVid);
		Map<String, Object> queryMap = new HashMap<>();
		queryMap.put("vid", id);
	int total = videoCommentService.getTotal(queryMap);
	model.addAttribute("commentTotal", total);
		return "home/video/details";
	}
	
	/**
	 * 保存视频留言
	 * @param comment
	 * @return
	 */
	@ResponseBody
	@PostMapping("/add_video_comment")
	public Map<String,Object> addVideoComment(VideoComment videoComment,HttpServletRequest request)
	{
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(videoComment.getContent())) {
			ret.put("msg", "请填写留言内容");
			return ret;
		}
		videoComment.setCreateTime(new Date());
		videoComment.setTid(tourist.getId());
		videoComment.setStatus(0);
		if(videoCommentService.add(videoComment)<=0) {
			ret.put("msg", "留言失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "留言成功");
		return ret;
	}
	
	/**
	 * 视频回复评论操作
	 * @param videoReply
	 * @param request
	 * @return
	 */
	@ResponseBody
	@PostMapping("/video_reply_comment")
	public Map<String,Object> replyComment(VideoReply videoReply,HttpServletRequest request){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(videoReply.getContent())) {
			ret.put("msg", "请填写回复内容");
			return ret;
		}
		if(StringUtils.isEmpty(videoReply.getVid())) {
			ret.put("msg", "请选择评论信息");
			return ret;
		}
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		videoReply.setTid(tourist.getId());
		videoReply.setCreateTime(new Date());
		if(videoReplyService.add(videoReply)<=0) {
			ret.put("msg", "回复评论失败,请联系管理员");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "回复评论成功");
		return ret ;
	}
	
}
