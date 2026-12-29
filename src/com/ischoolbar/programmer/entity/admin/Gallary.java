package com.ischoolbar.programmer.entity.admin;

import java.util.Date;

import org.springframework.stereotype.Component;

/**
 * 图片库实体类
 * @author llq
 *
 */
@Component
public class Gallary {
	private Long id;
	
	private String title;//标题
	
	private String photo;//旅游图片
	
	private Date createTime;//创建时间
	
	private int status;//状态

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

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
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
		return "Gallary [id=" + id + ", title=" + title + ", photo=" + photo + ", createTime=" + createTime
				+ ", status=" + status + "]";
	}
	
	
	
	
}
