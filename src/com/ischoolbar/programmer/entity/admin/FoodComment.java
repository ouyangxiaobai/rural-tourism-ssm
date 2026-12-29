package com.ischoolbar.programmer.entity.admin;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

/**
 * 美食评论实体类
 * @author llq
 *
 */
@Component
public class FoodComment {
	private Long id;
	
	private Long tid;//评论用户
	
	private Long fid;//美食id
	
	private String content;//评论内容
	
	private Date createTime;//创建时间
	
	private Date updateTime;
	
	private int status;//状态
	
	private FineFood fineFood;//美食
	
	private Tourist tourist;//用户
	
	
	private List<FoodReply> foodReply;
	
	

	public List<FoodReply> getFoodReply() {
		return foodReply;
	}

	public void setFoodReply(List<FoodReply> foodReply) {
		this.foodReply = foodReply;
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

	public Long getFid() {
		return fid;
	}

	public void setFid(Long fid) {
		this.fid = fid;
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

	public FineFood getFineFood() {
		return fineFood;
	}

	public void setFineFood(FineFood fineFood) {
		this.fineFood = fineFood;
	}

	public Tourist getTourist() {
		return tourist;
	}

	public void setTourist(Tourist tourist) {
		this.tourist = tourist;
	}

	@Override
	public String toString() {
		return "FoodComment [id=" + id + ", tid=" + tid + ", fid=" + fid + ", content=" + content + ", createTime="
				+ createTime + ", updateTime=" + updateTime + ", status=" + status + ", fineFood=" + fineFood
				+ ", tourist=" + tourist + "]";
	}
	
	
	
}
