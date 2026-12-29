package com.ischoolbar.programmer.service.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Service;

import com.ischoolbar.programmer.entity.admin.Notice;

/**
 * 通知接口
 * @author llq
 *
 */
@Service
public interface NoticeService {
	public Notice findByTitle(String title); //根据标题查询通知
	public Notice findById(@Param("id")Long id);//根据id查询通知
	public int add(Notice notice);//添加通知
	public int edit(Notice notice);//编辑通知
	public int delete(String ids);//删除通知
	public List<Notice> findList(Map<String, Object> queryMap);//分页查询通知
	public int getTotal(Map<String, Object> queryMap);//查询通知总条数
	public List<Notice> findTop5ByCreateTime();//根据创建时间查询通知
}
