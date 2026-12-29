package com.ischoolbar.programmer.controller.home;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.ischoolbar.programmer.service.admin.GallaryService;

/**
 * «∞Ã®’’∆¨ø‚¿‡øÿ÷∆∆˜
 * @author llq
 *
 */
@Controller
@RequestMapping("/home/gallary")
public class HomeGallaryController {
	

	@Autowired
	private GallaryService gallaryService;
	
	/**
	 *’’∆¨ø‚
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list",method=RequestMethod.GET)
	public ModelAndView welcome(ModelAndView model){
		model.addObject("gallaryList", gallaryService.findAll());
		model.setViewName("home/gallary/list");
		return model;
	}
	
	
	
	
}
