package com.ischoolbar.programmer.entity.admin;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Component;

/**
 * 视频评论实体类
 * @author llq
 *
 */
@Component
public class VideoComment {
	private Long id;
	
	private Long tid;//评论用户
	
	private Long vid;//视频id
	
	private String content;//评论内容
	
	private Date createTime;//创建时间
	
	
	private int status;//状态
	
	private Video video;//视频
	
	private Tourist tourist;//用户
	
	
	private List<VideoReply> videoReply;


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


	public Long getVid() {
		return vid;
	}


	public void setVid(Long vid) {
		this.vid = vid;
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


	public Video getVideo() {
		return video;
	}


	public void setVideo(Video video) {
		this.video = video;
	}


	public Tourist getTourist() {
		return tourist;
	}


	public void setTourist(Tourist tourist) {
		this.tourist = tourist;
	}


	public List<VideoReply> getVideoReply() {
		return videoReply;
	}


	public void setVideoReply(List<VideoReply> videoReply) {
		this.videoReply = videoReply;
	}


	@Override
	public String toString() {
		return "VideoComment [id=" + id + ", tid=" + tid + ", vid=" + vid + ", content=" + content + ", createTime="
				+ createTime + ", status=" + status + ", video=" + video + ", tourist=" + tourist + ", videoReply="
				+ videoReply + "]";
	}
	
	

	
	
}
