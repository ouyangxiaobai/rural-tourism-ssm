package com.ischoolbar.programmer.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.ischoolbar.programmer.service.admin.TouristService;

/**
 * 游客管理控制器
 * @author llq
 *
 */
@RequestMapping("/admin/tourist")
@Controller
public class TouristController {
	@Autowired
	private TouristService touristService;
	
	
	/**
	 * 游客列表页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.GET)
	public ModelAndView list(ModelAndView model){
		model.setViewName("tourist/list");
		return model;
	}
	

}
