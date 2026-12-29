package com.ischoolbar.programmer.entity.admin;

import java.math.BigDecimal;
import java.util.Date;

import org.springframework.stereotype.Component;

/**
 * 酒店实体类
 * @author llq
 *
 */
@Component
public class Hotel {
private Long id;
	
	private String photo;//封面图
	
	private String name;//名称
	
	private String details;//详情
	
	private String category;//类型
	
	private String address;//地址
	
	private BigDecimal price;//平均价
	
	private int raty;//平均评分
	
	private String comment;//点评
	
	private Integer status;//状态 
	
	private String info;//简短介绍
	
	private Date createTime;//创建时间
	
	private Date updateTime;//更新时间

	public String getInfo() {
		return info;
	}

	public void setInfo(String info) {
		this.info = info;
	}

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

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public int getRaty() {
		return raty;
	}

	public void setRaty(int raty) {
		this.raty = raty;
	}



	public String getComment() {
		return comment;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	@Override
	public String toString() {
		return "Hotel [id=" + id + ", photo=" + photo + ", name=" + name + ", details=" + details + ", category="
				+ category + ", address=" + address + ", price=" + price + ", raty=" + raty + ", comment=" + comment
				+ ", status=" + status + ", info=" + info + ", createTime=" + createTime + ", updateTime=" + updateTime
				+ "]";
	}
	
	
}
