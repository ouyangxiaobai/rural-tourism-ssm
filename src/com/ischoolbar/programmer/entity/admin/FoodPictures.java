package com.ischoolbar.programmer.entity.admin;

import java.util.Date;

import org.springframework.stereotype.Component;

/**
 * 美食相册实体类
 * @author llq
 *
 */
@Component
public class FoodPictures {
	private Long id;
	
	private String title;//标题
	
	private Long fid;//美食
	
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


	public Long getFid() {
		return fid;
	}

	public void setFid(Long fid) {
		this.fid = fid;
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
		return "FoodPictures [id=" + id + ", title=" + title + ", fid=" + fid + ", photo=" + photo + ", createTime="
				+ createTime + "]";
	}

	
	
	
	
}
