package com.ischoolbar.programmer.controller.home;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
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
import org.springframework.web.multipart.MultipartFile;

import com.ischoolbar.programmer.entity.admin.Comment;
import com.ischoolbar.programmer.entity.admin.HotelComment;
import com.ischoolbar.programmer.entity.admin.Tourist;
import com.ischoolbar.programmer.entity.admin.Video;
import com.ischoolbar.programmer.entity.admin.VideoComment;
import com.ischoolbar.programmer.service.admin.CommentService;
import com.ischoolbar.programmer.service.admin.FoodCommentService;
import com.ischoolbar.programmer.service.admin.HotelCommentService;
import com.ischoolbar.programmer.service.admin.TouristService;
import com.ischoolbar.programmer.service.admin.VideoCommentService;
import com.ischoolbar.programmer.service.admin.VideoService;

/**
 * 前台个人中心类控制器
 * @author llq
 *
 */
@Controller
@RequestMapping("/home/profile")
public class HomeProfileController {
	

	@Autowired
	private TouristService touristService;
	
	@Autowired
	private CommentService commentService;
	
	@Autowired
	private FoodCommentService foodCommentService;
	
	@Autowired
	private VideoService videoService;
	
	@Autowired
	private HotelCommentService hotelCommentService;
	
	@Autowired
	private VideoCommentService videoCommentService;
	
	/**
	 * 个人信息页面
	 * @param modelAndView
	 * @return
	 * @throws ParseException 
	 */
	@GetMapping("/profile")
	public String profile(Model model,HttpServletRequest request) throws ParseException {
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		Tourist findByName = touristService.findByName(tourist.getName());
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
		String format = simpleDateFormat.format(findByName.getBirthday());
		findByName.setBirthdays(format);
		model.addAttribute("tourists", findByName);
		return "/home/profile/profile";
	}
	
	
	/**
	 *修改个人信息操作 
	 * @param tourist
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit_profile")
	public Map<String, Object> profile(Tourist tourist,HttpServletRequest request){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(tourist.getName())) {
			ret.put("msg", "请填写用户名");
			return ret;
		}
		if(StringUtils.isEmpty(tourist.getPhone())) {
			ret.put("msg", "请填写手机号");
			return ret;
		}
		if(StringUtils.isEmpty(tourist.getEmail())) {
			ret.put("msg", "请填写邮箱");
			return ret;
		}
		String phone = tourist.getPhone();
		Tourist findByPhone = touristService.findByPhone(phone);
		if(findByPhone!=null) {
			if(!findByPhone.getId().equals(tourist.getId())) {
				ret.put("msg", "该手机号已存在");
				return ret;
			}
		}
		if(touristService.edit(tourist)<=0) {
			ret.put("msg", "用户信息更新失败");
			return ret;
		} 
		ret.put("type", "success");
		ret.put("msg", "修改个人信息成功");
		Tourist tourist2 = touristService.findByPhone(phone);
		request.getSession().setAttribute("tourist", tourist2);
		return ret;
		
	}
	
	
	/**
	 * 我的评论列表
	 * @param model
	 * @param request
	 * @return
	 */
	@GetMapping("/my_comment_list")
	public String myCommentList(Model model,HttpServletRequest request) {
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		List<Comment> findByTouristId = commentService.findByTouristId(tourist.getId());
		model.addAttribute("commentList", findByTouristId);
		model.addAttribute("foodCommentList", foodCommentService.findByTouristId(tourist.getId()));
		List<VideoComment> videoCommentList = videoCommentService.findByTouristId(tourist.getId());
		model.addAttribute("videoCommentList", videoCommentList);
		List<HotelComment> hotelCommentList = hotelCommentService.findByTouristId(tourist.getId());
		model.addAttribute("hotelCommentList", hotelCommentList);
		return "/home/profile/my_comment_list";
	}
	
	/**
	 * 删除我的留言记录
	 * @param id
	 * @return
	 */
	@ResponseBody
	@PostMapping("/delete_comment")
	public Map<String,Object> deleteComment(@RequestParam(name="id")Long id){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		try {
			commentService.delete(id+"");
		}catch (Exception e) {
			ret.put("msg", "留言删除失败,该留言下有回复数据");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "留言删除成功");
		return ret;
	}
	
	
	
	/**
	 * 删除我的美食留言记录
	 * @param id
	 * @return
	 */
	@ResponseBody
	@PostMapping("/food_delete_comment")
	public Map<String,Object> foodDeleteComment(@RequestParam(name="id")Long id){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		try {
			foodCommentService.delete(id+"");
		}catch (Exception e) {
			ret.put("msg", "留言删除失败,该留言下有回复数据");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "留言删除成功");
		return ret;
	}
	
	

	/**
	 * 删除我的视频留言记录
	 * @param id
	 * @return
	 */
	@ResponseBody
	@PostMapping("/video_delete_comment")
	public Map<String,Object> videoDeleteComment(@RequestParam(name="id")Long id){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		try {
			videoCommentService.delete(id+"");
		}catch (Exception e) {
			ret.put("msg", "留言删除失败,该留言下有回复数据");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "留言删除成功");
		return ret;
	}
	
	/**
	 * 我的视频列表
	 * @param model
	 * @param request
	 * @return
	 */
	@GetMapping("/my_video_list")
	public String myVideoList(Model model,HttpServletRequest request) {
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		List<Video> findByTid = videoService.findByTid(tourist.getId());
		model.addAttribute("videoList", findByTid);
		return "/home/profile/my_video_list";
	}
	
	/**
	 * 上传视频
	 * @param video
	 * @param request
	 * @return
	 */
	@ResponseBody
	@PostMapping("/upload_video")
	public Map<String,String> uploadVideo(MultipartFile video,HttpServletRequest request){
		Map<String, String> ret = new HashMap<String, String>();
		if(video == null){
			ret.put("type", "error");
			ret.put("msg", "选择要上传的视频！");
			return ret;
		}
		if(video.getSize() > 1024*1024*1024){
			ret.put("type", "error");
			ret.put("msg", "视频大小不能超过10M！");
			return ret;
		}
		//获取视频后缀
		String suffix = video.getOriginalFilename().substring(video.getOriginalFilename().lastIndexOf(".")+1,video.getOriginalFilename().length());
		if(!"mov,mp4,avi".toUpperCase().contains(suffix.toUpperCase())){
			ret.put("type", "error");
			ret.put("msg", "请上传视频格式！");
			return ret;
		}
		String savePath = request.getServletContext().getRealPath("/") + "/resources/video/";
		File savePathFile = new File(savePath);
		if(!savePathFile.exists()){
			//若不存在改目录，则创建目录
			savePathFile.mkdir();
		}
		String filename = new Date().getTime()+"."+suffix;
		try {
			//将文件保存至指定目录
			video.transferTo(new File(savePath+filename));
		}catch (Exception e) {
			// TODO Auto-generated catch block
			ret.put("type", "error");
			ret.put("msg", "保存文件异常！");
			e.printStackTrace();
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "视频上传成功！");
		ret.put("filepath",request.getServletContext().getContextPath() + "/resources/video/" + filename );
		return ret;
	}
	
	/**
	 * 添加视频操作
	 * @param video
	 * @param request
	 * @return
	 */
	@ResponseBody
	@PostMapping("/add_video")
	public Map<String,Object> addVideo(Video video,HttpServletRequest request){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(video.getTitle())) {
			ret.put("msg", "请填写视频标题");
			return ret;
		}
		if(StringUtils.isEmpty(video.getType())) {
			ret.put("msg", "请填写视频类型");
			return ret;
		}
		if(StringUtils.isEmpty(video.getPhoto())) {
			ret.put("msg", "请上传封面图");
			return ret;
		}
		if(StringUtils.isEmpty(video.getVideoPath())) {
			ret.put("msg", "请上传视频");
			return ret;
		}
		if(StringUtils.isEmpty(video.getContent())) {
			ret.put("msg", "请填写视频内容");
			return ret;
		}
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		video.setTid(tourist.getId());
		video.setCreateTime(new Date());
		if(videoService.add(video)<=0) {
			ret.put("msg", "视频信息添加失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg","视频信息添加成功");
		return ret;
	}
	/**
	 * 根据id获取视频信息
	 * @param id
	 * @return
	 */
	@ResponseBody
	@GetMapping("/get_video")
	public Video getVideo(@RequestParam(name="id")Long id) {
		Video video = videoService.findById(id);
		return video;
	}
	
	/**
	 * 编辑视频信息
	 * @param video
	 * @return
	 */
	@PostMapping("/edit_video")
	@ResponseBody
	public Map<String,Object> editVideo(Video video){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(video.getTitle())) {
			ret.put("msg", "请填写视频标题");
			return ret;
		}
		if(StringUtils.isEmpty(video.getType())) {
			ret.put("msg", "请填写视频类型");
			return ret;
		}
		if(StringUtils.isEmpty(video.getPhoto())) {
			ret.put("msg", "请上传封面图");
			return ret;
		}
	
		if(StringUtils.isEmpty(video.getContent())) {
			ret.put("msg", "请填写视频内容");
			return ret;
		}
		if(videoService.edit(video)<=0) {
			ret.put("msg", "视频信息编辑失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg","视频信息编辑成功");
		return ret;
	}
	
	/**
	 * 删除视频信息
	 * @param id
	 * @return
	 */
	@ResponseBody
	@PostMapping("/delte_video")
	public Map<String,Object> deleteVideo(@RequestParam(name="id")Long id){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		try {
			 videoService.delete(id+"");
		}catch (Exception e) {
			// TODO: handle exception
			ret.put("msg", "视频信息删除失败,该视频下有留言或者评论");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "视频信息删除成功");
		return ret;
	}
	

	/**
	 * 删除我的酒店留言记录
	 * @param id
	 * @return
	 */
	@ResponseBody
	@PostMapping("/hotel_delete_comment")
	public Map<String,Object> hotelDeleteComment(@RequestParam(name="id")Long id){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		try {
			hotelCommentService.delete(id+"");
		}catch (Exception e) {
			ret.put("msg", "酒店留言删除失败,该留言下有回复数据");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "留言删除成功");
		return ret;
	}
	
	
	/**
	 * 修改密码操作
	 * @param model
	 * @param request
	 * @return
	 */
	@GetMapping("/edit_password")
	public String editPassword(Model model,HttpServletRequest request) {
		return "/home/profile/edit_password";
	}
	
	/**
	 * 修改密码操作
	 * @param oldPassword
	 * @param newPassword
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit_password")
	public Map<String,Object> editPassword(@RequestParam(name="oldPassword")String oldPassword,@RequestParam(name="newPassword")String newPassword
			,HttpServletRequest request
			){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(oldPassword)) {
			ret.put("msg", "请填写旧密码");
			return ret;
		}
		
		if(StringUtils.isEmpty(newPassword)) {
			ret.put("msg", "请填写新密码");
			return ret;
		}
		Tourist tourist = (Tourist) request.getSession().getAttribute("tourist");
		if(!tourist.getPassword().equals(oldPassword)) {
			ret.put("msg", "旧密码错误");
			return ret;
		}
		tourist.setPassword(newPassword);
		if(touristService.editPassword(tourist)<=0) {
			ret.put("msg", "用户密码修改失败");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "密码修改成功");
		request.getSession().setAttribute("tourist", tourist);
		return ret;
	}
}
