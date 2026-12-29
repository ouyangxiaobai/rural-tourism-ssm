package com.ischoolbar.programmer.entity.admin;

import java.util.Date;

import org.springframework.stereotype.Component;

/**
 * 景点攻略实体类
 * @author llq
 *
 */
@Component
public class Strategy {
	private Long id;
	
	private String title;//标题
	
	private String times;//时间
	
	private String content;//内容
	
	private String requireds;//要求
	
	private Long sid;//景点Id
	
	private Date createTime;
	
	private Date updateTime;
	

	public Date getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	public Date getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public Long getSid() {
		return sid;
	}

	public void setSid(Long sid) {
		this.sid = sid;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getTimes() {
		return times;
	}

	public void setTimes(String times) {
		this.times = times;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getRequireds() {
		return requireds;
	}

	public void setRequireds(String requireds) {
		this.requireds = requireds;
	}

	@Override
	public String toString() {
		return "Strategy [id=" + id + ", title=" + title + ", times=" + times + ", content=" + content + ", requireds="
				+ requireds + "]";
	}
	
	
	
	
}
