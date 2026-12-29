package com.ischoolbar.programmer.entity.admin;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

/**
 * 景点留言实体类
 * @author llq
 *
 */
@Component
public class Comment {
	private Long id;
	
	private Long tid;//评论用户
	
	private Long sid;//风景id
	
	private String content;//评论内容
	
	private Date createTime;//创建时间
	
	private Date updateTime;
	
	private int status;//状态
	
	
	private Scenic scenic;//风景
	
	private Tourist tourist;//用户
	
	
	private List<ScenicReply> scenicReplyList;
	
	

	public List<ScenicReply> getScenicReplyList() {
		return scenicReplyList;
	}

	public void setScenicReplyList(List<ScenicReply> scenicReplyList) {
		this.scenicReplyList = scenicReplyList;
	}

	public Date getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public Scenic getScenic() {
		return scenic;
	}

	public void setScenic(Scenic scenic) {
		this.scenic = scenic;
	}

	public Tourist getTourist() {
		return tourist;
	}

	public void setTourist(Tourist tourist) {
		this.tourist = tourist;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getTid() {
		return tid;
	}

	public void setTid(Long tid) {
		this.tid = tid;
	}

	public Long getSid() {
		return sid;
	}

	public void setSid(Long sid) {
		this.sid = sid;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Date getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "Comment [id=" + id + ", tid=" + tid + ", sid=" + sid + ", content=" + content + ", createTime="
				+ createTime + ", status=" + status + "]";
	}
	
	
}
