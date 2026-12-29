<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<html lang="en">
<head>
<title>乡村振兴宣传网站-视频详情</title>
<!-- Required meta tags -->
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<%@include file="../common/header.jsp"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<style type="text/css">
.video-icon {
	position: absolute;
	top: 50%;
	left: 50%;
	transform: translate(-50%, -50%);
	height: 100px;
	width: 100px;
	background: rgba(48, 79, 71, 0.1);
	border: 10px solid rgba(48, 79, 71, 0.5);
	border-radius: 50%;
	text-align: center;
	line-height: 110px;
	cursor: pointer;
}

.about-video .video-icon i::before {
	font-size: 40px;
}

.r-reply-btn {
	font-weight: 700;
	font-size: 15px;
	text-transform: capitalize;
	color: #33fd40;
}
.p-review-card.reply-card{
padding-left:50px;
}
</style>
</head>
<body>

	<%@include file="../common/top.jsp"%>

	<!-- ===============  breadcrumb area start =============== -->
	<div class="breadcrumb-area">
		<div class="container">
			<div class="row">
				<div class="col-lg-12 col-md-12 col-sm-12">
					<div class="breadcrumb-wrap">
						<h2>视频详情</h2>
						<ul class="breadcrumb-links">
							<li><a href="../../home/index/index">首页</a> <i
								class="bx bx-chevron-right"></i></li>
							<li>视频详情</li>
						</ul>
					</div>
				</div>
			</div>
		</div>
	</div>
	<!-- ===============  breadcrumb area end =============== -->

	<!-- ===============  Blog wrapper area start =============== -->
	<div class="blog-details-wrapper pt-90">
		<div class="container">
			<div class="row">
				<div class="col-lg-8">
					<div class="blog-details">
						<div class="blog-title-xl">
							<h3>${video.title}</h3>
							<div class="blog-info-xl">
								<a class="blog-writer" href="#"><i class="flaticon-user"></i>${video.tourist.name}</a>
								<a class="blog-comment" href="#"><i class="flaticon-comment"></i><span>${commentTotal}</span>评论</a>
							</div>
						</div>
						<div class="blog-img-xl">
							<img src="${video.photo}" alt="" class="img-fluid">
							<div class="about-wrapper-left">
								<div class="about-video wow fadeInUp animated"
									data-wow-delay="300ms" data-wow-duration="1500ms">
									<img src="${video.photo}" alt="${video.photo}"
										class="img-fluid"> <a class="video-icon"
										href="${video.videoPath}"> <i
										class="flaticon-play-button-arrowhead"></i>
									</a>
								</div>
							</div>
							<div class="blog-date">
								<i class="flaticon-calendar"></i>
								<fmt:formatDate value="${video.createTime}" type="Date" />
							</div>
						</div>
						<div class="blog-texts mt-30">
							<p>${video.content}</p>
							<div class="blog-qoute">
								<i class="bx bxs-quote-right qoute-icon"></i> <strong>
									${video.introduce} </strong>
							</div>
						</div>
						<div class="blog-bottom">
							<div class="blog-tags">
								<h5>类型:</h5>
								<ul>
									<li><a href="#">${video.type }</a></li>

								</ul>
							</div>

						</div>

						<div class="blog-comments">
							<h5>${commentTotal}条评论</h5>
							<ul>
								<c:forEach items="${videoCommentList}" var="videoComment">
									<li>
										<div class="commentor">
											<div class="commentotor-img">
												<c:if test="${videoComment.tourist.photo==null}">
													<img src="../../resources/home/images/package/pr-1.png"
														alt="" style="width: 75px; height: 75px;">

												</c:if>
												<c:if test="${videoComment.tourist.photo!=null}">
													<img src="${videoComment.tourist.photo}" alt=""
														style="width: 75px; height: 75px;">
												</c:if>
											</div>
											<div class="commentor-id">
												<strong> ${videoComment.tourist.name} </strong>
												<p>
													<span> <fmt:formatDate
															value="${videoComment.createTime}" type="both" />
													</span>
												</p>
											</div>
										</div>
										<p class="comment">${videoComment.content }</p> <c:if
											test="${tourist!=null}">
											<c:if test="${videoComment.tourist.id!=tourist.id}">
												<a href="javascript:void(0);" data-id="${videoComment.id}"
													class="r-reply-btn"><i class='bx bx-reply'></i> 回复 </a>
											</c:if>
										</c:if>
									</li>
									<c:forEach items="${videoComment.videoReply}" var="reply">
										<li class="p-review-card reply-card">
											<div class="p-review-info">
												<div class="p-reviewr-img">
													<c:if test="${reply.tourist.
																photo==null}">
														<img src="../../resources/home/images/package/pr-1.png"
															alt="" style="width: 75px; height: 75px;">

													</c:if>
													<c:if test="${reply.tourist.
																photo!=null}">
														<img src="${reply.tourist.photo}" alt=""
															style="width: 75px; height: 75px;">
													</c:if>
												</div>
												<div class="p-reviewer-info">
													<strong>${reply.tourist.name}&nbsp;回复:${videoComment.tourist.name}</strong>
													<p>
														<fmt:formatDate value="${reply.createTime}" type="both" />
													</p>
													<ul class="review-star">

													</ul>
												</div>
											</div>
											<div class="p-review-texts">
												<p>${reply.content}</p>
											</div> <c:if test="${tourist!=null}">
												<c:if test="${reply.tourist.id!=tourist.id}">
													<a href="javascript:void(0);" data-id="${reply.vid}"
														class="r-reply-btn"><i class='bx bx-reply'></i> 回复 </a>
												</c:if>
											</c:if>
										</li>
									</c:forEach>
								</c:forEach>



							</ul>
						</div>
						<div class="blog-reply">
							<form id="comment-form">
								<h5>赶快留言评论吧！</h5>
								<div class="row">
									<input name="vid" value="${video.id}" type="hidden" />
									<div class="col-lg-12">
										<textarea cols="30" rows="7" name="content"
											id="comment-content" placeholder="请填写你留言的内容"></textarea>
									</div>
									<div class="col-lg-12">

										<c:if test="${tourist!=null}">
											<input type="button" id="comment-save-btn" value="确定">
										</c:if>
										<c:if test="${tourist==null}">
											<input type="button"
												onclick="window.location.href='../../home/index/sign_in'"
												value="请先去登录">
										</c:if>
									</div>
								</div>
							</form>
						</div>

					</div>
				</div>
				<div class="col-lg-4">
					<div class="blog-sidebar">
						<div class="sidebar-searchbox">
							<div class="input-group search-box"></div>
						</div>


						<div class="row">

							<div class="col-lg-12 col-md-6">
								<div class="sidebar-banner mt-40">
									<img src="../../resources/home/images/sidebar-banner.png"
										alt="" class="img-fluid">
									<div class="sidebar-banner-overlay">
										<div class="sidebar-content">
											<h3>欢迎评论留言哦！一起分享生活美好！</h3>
											<div class="sidebar-banner-btn"></div>
										</div>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
	<!-- ===============  Blog wrapper area end =============== -->


	<!-- Modal -->
	<div class="modal fade" id="replyCommentModal" tabindex="-1"
		aria-labelledby="exampleModalLabel" aria-hidden="true">
		<div class="modal-dialog">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="replyCommentModal">留言回复</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<form id="reply-comment-form">
						<input type="hidden" name="vid" id="edit-vid" />
						<div class="mb-3">
							<label for="replyComment" class="form-label">回复内容</label>
							<textarea class="form-control" placeholder="回复内容" name="content"
								id="reply-content" rows="3">
  </textarea>
						</div>

					</form>


				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">关闭</button>
					<button type="button" id="reply-comment-save-btn"
						class="btn btn-primary">保存</button>
				</div>
			</div>
		</div>
	</div>
	<%@include file="../common/footer.jsp"%>

	<script type="text/javascript">
//保存评论操作
$("#comment-save-btn").click(function(){
	var content=$("#comment-content").val();
	if(content==""){
		showWarningMsg("请填写内容");
		return;
	}
	var data=$("#comment-form").serialize();
	ajaxRequest('add_video_comment','POST',data,function(){
		showSuccessMsg("留言成功",function(){
			window.location.reload();
		});
	})
})


//回复模态框打开
$(".r-reply-btn").click(function(){
	$("#edit-vid").val($(this).attr("data-id"))
	$("#replyCommentModal").modal("show");
})

//回复操作
$("#reply-comment-save-btn").click(function(){
	var content=$("#reply-content").val();
	if(content==""){
		showWarningMsg("请填写回复内容");
		return;
	}
	var data=$("#reply-comment-form").serialize();
	ajaxRequest('video_reply_comment','POST',data,function(result){
		showSuccessMsg("回复评论成功",function(){
			window.location.reload();
		});
	})
	
})

</script>

</body>
</html>