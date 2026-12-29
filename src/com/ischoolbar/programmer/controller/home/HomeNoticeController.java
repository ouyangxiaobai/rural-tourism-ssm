package com.ischoolbar.programmer.controller.home;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ischoolbar.programmer.entity.admin.Notice;
import com.ischoolbar.programmer.page.admin.Page;
import com.ischoolbar.programmer.service.admin.NoticeService;

/**
 * 前台通知类控制器
 * @author llq
 *
 */
@Controller
@RequestMapping("/home/notice")
public class HomeNoticeController {
	
	
	@Autowired
	private NoticeService noticeService;

	/**
	 * 通知列表
	 * @param modelAndView
	 * @return
	 */
	@GetMapping("/list")
	public String list(Model model,Notice notice,Page page
			) {
		if(page.getPage()<=0) {
			page.setPage(0);
		}
		page.setRows(15);
		model.addAttribute("page", page);
		Map<String,Object> queryMap = new HashMap<>();
		queryMap.put("title",notice.getTitle());
		queryMap.put("offset", page.getOffset());
		queryMap.put("pageSize", page.getRows());
		queryMap.put("status", 0);
		model.addAttribute("noticeList", noticeService.findList(queryMap));
		model.addAttribute("total",noticeService.getTotal(queryMap));
		model.addAttribute("notice",notice);
		return "home/notice/list";
	}
	
	
	/**
	 * 根据id查看通知详情
	 * @param id
	 * @return
	 */
	@GetMapping("/details")
	public String details(@RequestParam(name="id")Long id,Model model) {
		Notice findById = noticeService.findById(id);
		model.addAttribute("notice", findById);
		model.addAttribute("findTop5", noticeService.findTop5ByCreateTime());
		return "home/notice/details";
	}
	
}
