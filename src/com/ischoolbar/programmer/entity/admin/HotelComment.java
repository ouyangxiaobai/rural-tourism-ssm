package com.ischoolbar.programmer.entity.admin;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

/**
 * 酒店评论实体类
 * @author llq
 *
 */
@Component
public class HotelComment {
	private Long id;
	
	private Long tid;//评论用户
	
	private Long hid;//酒店id
	
	private String content;//评论内容
	
	private Date createTime;//创建时间
	
	private Date updateTime;
	
	private int status;//状态
	
	private Hotel hotel;//酒店
	
	private Tourist tourist;//用户
	
	private List<HotelReply> hotelReplies;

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

	public Long getHid() {
		return hid;
	}

	public void setHid(Long hid) {
		this.hid = hid;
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

	public Date getUpdateTime() {
		return updateTime;
	}

	public void setUpdateTime(Date updateTime) {
		this.updateTime = updateTime;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public Hotel getHotel() {
		return hotel;
	}

	public void setHotel(Hotel hotel) {
		this.hotel = hotel;
	}

	public Tourist getTourist() {
		return tourist;
	}

	public void setTourist(Tourist tourist) {
		this.tourist = tourist;
	}

	public List<HotelReply> getHotelReplies() {
		return hotelReplies;
	}

	public void setHotelReplies(List<HotelReply> hotelReplies) {
		this.hotelReplies = hotelReplies;
	}

	@Override
	public String toString() {
		return "HotelComment [id=" + id + ", tid=" + tid + ", hid=" + hid + ", content=" + content + ", createTime="
				+ createTime + ", updateTime=" + updateTime + ", status=" + status + ", hotel=" + hotel + ", tourist="
				+ tourist + ", hotelReplies=" + hotelReplies + "]";
	}
	
	
	
	
}
