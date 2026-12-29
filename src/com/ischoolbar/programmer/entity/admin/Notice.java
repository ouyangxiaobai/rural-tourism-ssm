package com.ischoolbar.programmer.entity.admin;

import java.util.Date;

import org.springframework.stereotype.Component;

/**
 * 通知实体类
 * @author llq
 *
 */
@Component
public class Notice {
	private Long id;
	
	private String title;//标题
	
	private String photo;//图片
	
	private String details;//详情;
	
	private int viewNumber;//浏览量
	
	private String author;//发布人
	
	private String category;//分类
	
	private String summary;//总结
	
	private Date createTime; //创建时间

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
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

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	public int getViewNumber() {
		return viewNumber;
	}

	public void setViewNumber(int viewNumber) {
		this.viewNumber = viewNumber;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	public Date getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	@Override
	public String toString() {
		return "Notice [id=" + id + ", title=" + title + ", details=" + details + ", viewNumber=" + viewNumber
				+ ", author=" + author + ", category=" + category + ", summary=" + summary + ", createTime="
				+ createTime + "]";
	}
	
}
