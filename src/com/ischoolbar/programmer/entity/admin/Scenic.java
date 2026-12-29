package com.ischoolbar.programmer.entity.admin;

import java.math.BigDecimal;
import java.util.Date;

import org.springframework.stereotype.Component;

/**
 * 家乡景点实体类
 * @author llq
 *
 */
@Component
public class Scenic {
	private Long id;
	
	private String title;//标题
	
	private String photo;//封面图
	
	private String details;//详情
	
	private String type;//类型
	
	private BigDecimal price;//预计价格
	
	private String people;//人数
	
	private String departTime;//绝佳旅游时间
	
	private String address;//所属地点
	
	private int days;//天数
	
	private String noteAttention;//注意事项
	
	private Date createTime;//创建时间
	
	private Date updateTime;//更新时间

	
	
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

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public String getPeople() {
		return people;
	}

	public void setPeople(String people) {
		this.people = people;
	}

	

	public String getDepartTime() {
		return departTime;
	}

	public void setDepartTime(String departTime) {
		this.departTime = departTime;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getDays() {
		return days;
	}

	public void setDays(int days) {
		this.days = days;
	}

	public String getNoteAttention() {
		return noteAttention;
	}

	public void setNoteAttention(String noteAttention) {
		this.noteAttention = noteAttention;
	}

	public Date getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}


	public Date getCreateTime() {
		return createTime;
	}

	public void setCreateTime(Date createTime) {
		this.createTime = createTime;
	}

	
	
}
