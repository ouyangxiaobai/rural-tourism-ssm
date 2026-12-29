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
import org.springframework.web.servlet.ModelAndView;

import com.github.pagehelper.util.StringUtil;
import com.ischoolbar.programmer.entity.admin.FineFood;
import com.ischoolbar.programmer.entity.admin.Scenic;
import com.ischoolbar.programmer.entity.admin.Tourist;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.FineFoodService;
import com.ischoolbar.programmer.service.admin.NoticeService;
import com.ischoolbar.programmer.service.admin.ScenicService;
import com.ischoolbar.programmer.service.admin.TouristService;

/**
 * 前台首页类控制器
 * @author llq
 *
 */
@Controller
@RequestMapping("/home/index")
public class HomeIndexController {
	

	@Autowired
	private TouristService touristService;
	
	@Autowired
	private ScenicService scenicService;
	
	@Autowired
	private NoticeService noticeService;
	
	@Autowired
	private FineFoodService fineFoodService;
	
	/**
	 *首页
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/index",method=RequestMethod.GET)
	public ModelAndView welcome(ModelAndView model){
		List<Scenic> findTop5ByCreateTime = scenicService.findTop5ByCreateTime();
		model.addObject("scenicList", findTop5ByCreateTime);
		model.addObject("noticeList", noticeService.findTop5ByCreateTime());
		model.setViewName("home/index/index");
		return model;
	}
	
	/**
	 * 注册页面
	 * @param model
	 * @return
	 */
	@GetMapping("/sign_up")
	public ModelAndView signUp(ModelAndView model){
		model.setViewName("home/index/sign_up");
		return model;
	}
	
	/**
	 * 注册操作
	 * @param tourist
	 * @return
	 */
	@ResponseBody
	@PostMapping("/sign_up")
	public Map<String,Object> signUp(Tourist tourist,HttpServletRequest request){
		Map<String, Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(tourist.getName())) {
			ret.put("msg", "用户名不能为空");
			return ret;
		}
		if(StringUtils.isEmpty(tourist.getPassword())) {
			ret.put("msg", "密码不能为空");
			return ret;
		}
		if(StringUtils.isEmpty(tourist.getPhone())) {
			ret.put("msg", "手机号不能为空");
			return ret;
		}
		Tourist findByName = touristService.findByName(tourist.getName());
		if(findByName!=null) {
			ret.put("msg", "该用户名已存在");
			return ret;
		}
		Tourist findByPhone = touristService.findByPhone(tourist.getPhone());
		if(findByPhone!=null) {
			ret.put("msg", "该手机号已被注册");
			return ret;
		}
		tourist.setBirthday(new Date());
		if(touristService.add(tourist)<=0) {
			ret.put("msg", "用户注册失败");
		}
	
		request.getSession().setAttribute("tourist", tourist);
		ret.put("type", "success");
		ret.put("msg", "用户注册成功");
		return ret;
	}
	
	/**
	 * 登录页面
	 * @param modelAndView
	 * @return
	 */
	@GetMapping("/sign_in")
	public ModelAndView signIn(ModelAndView model) {
		model.setViewName("home/index/sign_in");
		return model;
	}
	/**
	 * 忘记密码页面
	 * @param modelAndView
	 * @return
	 */
	@GetMapping("/forget_password")
	public ModelAndView fogetPassword(ModelAndView model) {
		model.setViewName("home/index/forget_password");
		return model;
	}
	
	
	/**
	 * 登录操作
	 * @param tourist
	 * @return
	 */
	@ResponseBody
	@PostMapping("/sign_in")
	public Map<String,Object> signIn(Tourist tourist,@RequestParam(name="cpacha")String cpacha,HttpServletRequest request){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtil.isEmpty(tourist.getName())) {
			ret.put("msg", "请填写用户名称");
			return ret; 
		}
		if(StringUtil.isEmpty(tourist.getPassword())) {
			ret.put("msg", "请填写用户密码");
			return ret; 
		}
		if(StringUtil.isEmpty(cpacha)) {
			ret.put("msg", "请填写验证码");
			return ret; 
		}
		String sessionCpacha = (String) request.getSession().getAttribute("loginCpacha");
		if(!sessionCpacha.equalsIgnoreCase(cpacha)) {
			ret.put("msg", "验证码错误");
			return ret;
		}
		Tourist findByName = touristService.findByName(tourist.getName());
		if(findByName==null) {
			ret.put("msg","该用户名不存在,请先去注册");
			return ret;
		}
		if(!findByName.getPassword().equals(tourist.getPassword())) {
			ret.put("msg", "用户密码不正确");
			return ret;
		}
		if(findByName.getStatus()==Tourist.TOURIST_STATUS_OFF) {
			ret.put("msg", "该用户已被冻结");
			return ret;
		}
		request.getSession().setAttribute("tourist", findByName);
		ret.put("type", "success");
		ret.put("msg", "登录成功");
		return ret;
	}
	
	/**
	 * 注销操作
	 * @param request
	 * @return
	 */
	@GetMapping("/logout")
	public String logout(HttpServletRequest request) {
		request.getSession().setAttribute("tourist", null);
		return "redirect:/home/index/index";
	}
	
	
	/**
	 * 首页搜索
	 * @param model
	 * @param type
	 * @param title
	 * @return
	 */
	@GetMapping("/search")
	public String search(Model model,@RequestParam(name="type")int type,@RequestParam(name="title")String title,Page page) {
		if(type==0) {
			//表示风景
			Scenic scenic = new Scenic();
			scenic.setTitle(title);
			Map<String,Object> queryMap = new HashMap<>();
			queryMap.put("title", title);
			queryMap.put("offset", 0);
			queryMap.put("pageSize",15);
			model.addAttribute("scenicList", scenicService.findList(queryMap));
			model.addAttribute("total",scenicService.getTotal(queryMap));
			model.addAttribute("scenic", scenic);
			page.setRows(15);
			model.addAttribute("page", page);
			return "home/scenic/list";
		}else {
			//表示美食
			FineFood fineFood = new FineFood();
			fineFood.setName(title);
			Map<String,Object> queryMap = new HashMap<>();
			queryMap.put("name", title);
			queryMap.put("offset", 0);
			queryMap.put("pageSize", 15);
			model.addAttribute("foodList", fineFoodService.findList(queryMap));
			model.addAttribute("total",fineFoodService.getTotal(queryMap));
			model.addAttribute("fineFood",fineFood);
			page.setRows(15);
			model.addAttribute("page", page);
			return "home/fine_food/list";
		}
	}
	
	
	/**
	 * 找回密码操作
	 * @param tourist
	 * @return
	 */
	@ResponseBody
	@PostMapping("/forget_password")
	public Map<String,Object> forgetPassword(Tourist tourist,@RequestParam(name="cpacha")String cpacha,HttpServletRequest request){
		Map<String,Object> ret = new HashMap<>();
		ret.put("type", "error");
		if(StringUtils.isEmpty(tourist.getName())) {
			ret.put("msg", "请填写用户名");
			return ret;
		}
		if(StringUtils.isEmpty(tourist.getPhone())) {
			ret.put("msg", "请填写手机号");
			return ret;
		}
		if(StringUtils.isEmpty(tourist.getPassword())) {
			ret.put("msg", "请填写新密码");
			return ret;
		}
		String cpachas = (String) request.getSession().getAttribute("forgetCpacha");
		if(!cpacha.equalsIgnoreCase(cpachas)) {
			ret.put("msg", "验证码不正确");
			return ret;
		}
		Tourist findByName = touristService.findByName(tourist.getName());
		if(findByName==null) {
			ret.put("msg", "未找到该用户名");
			return ret;
		}
		String phone = findByName.getPhone();
		if(!tourist.getPhone().equals(phone)) {
			ret.put("msg", "输入的手机号不匹配");
			return ret;
		}
		findByName.setPassword(tourist.getPassword());
		if( touristService.editPassword(findByName)<=0) {
			ret.put("msg", "找回密码失败,请联系管理员");
			return ret;
		}
		ret.put("type", "success");
		ret.put("msg", "找回密码成功");
		return ret;
	}
	
}
