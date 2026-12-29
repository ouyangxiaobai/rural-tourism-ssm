package com.ischoolbar.programmer.entity.admin;

import java.util.Date;

import org.springframework.stereotype.Component;

/**
 * 视频实体类
 * @author llq
 *
 */
@Component
public class Video {
	private Long id;
	
	private String title;//标题
	
	private String type;//类型
	
	private String content;//内容
	
	private String videoPath;//视频路径
	
	private String photo;//封面图
	
	private String videoPhoto;//视频封面图
	
	private String introduce;//介绍
	
	private int status;//状态
	
	private Date createTime;//创建时间
	
	private Long tid;//发布用户
	
	private Tourist tourist;//用户
	
	

	public Tourist getTourist() {
		return tourist;
	}

	public void setTourist(Tourist tourist) {
		this.tourist = tourist;
	}

	public Long getTid() {
		return tid;
	}

	public void setTid(Long tid) {
		this.tid = tid;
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

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public String getVideoPath() {
		return videoPath;
	}

	public void setVideoPath(String videoPath) {
		this.videoPath = videoPath;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public String getVideoPhoto() {
		return videoPhoto;
	}

	public void setVideoPhoto(String videoPhoto) {
		this.videoPhoto = videoPhoto;
	}

	

	public String getIntroduce() {
		return introduce;
	}

	public void setIntroduce(String introduce) {
		this.introduce = introduce;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Video [title=" + title + ", type=" + type + ", content=" + content + ", videoPath=" + videoPath
				+ ", photo=" + photo + ", videoPhoto=" + videoPhoto + ", introduce=" + introduce + "]";
	}
	
	
}

