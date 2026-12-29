package com.ischoolbar.programmer.entity.admin;

import java.util.Date;

import org.springframework.stereotype.Component;

/**
 * 景点留言回复实体类
 * @author llq
 *
 */
@Component
public class ScenicReply {
	private Long id;
	
	private Long tid;//回复用户
	
	private Long cid;//留言id
	
	private String content;//回复内容
	
	private Date createTime;//创建时间
	
	private int status;//状态
	
	private Tourist tourist;//用户
	
	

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

	public Long getCid() {
		return cid;
	}

	public void setCid(Long cid) {
		this.cid = cid;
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

	public Tourist getTourist() {
		return tourist;
	}

	public void setTourist(Tourist tourist) {
		this.tourist = tourist;
	}

	@Override
	public String toString() {
		return "ScenicReply [id=" + id + ", tid=" + tid + ", cid=" + cid + ", content=" + content + ", createTime="
				+ createTime + ", status=" + status + ", tourist=" + tourist + "]";
	}

	
	
	
}
