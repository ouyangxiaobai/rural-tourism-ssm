package com.ischoolbar.programmer.entity.admin;

import java.util.Date;

import org.springframework.stereotype.Component;

/**
 * 景点相册实体类
 * @author llq
 *
 */
@Component
public class ScenicPictures {
	private Long id;
	
	private String title;//标题
	
	private Long sid;//景点
	
	private String photo;//图片
	
	private Date createTime;//创建时间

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

	public Long getSid() {
		return sid;
	}

	public void setSid(Long sid) {
		this.sid = sid;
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

	@Override
	public String toString() {
		return "ScenicPictures [id=" + id + ", title=" + title + ", sid=" + sid + ", photo=" + photo + ", createTime="
				+ createTime + "]";
	}
	
	
	
}
