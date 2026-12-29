<!doctype html>
<html lang="en">
<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>  

<head>
<title>乡村振兴宣传网站-景点风光详情</title>
<!-- Required meta tags -->
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<%@include file="../common/header.jsp"%>
<style type="text/css">
.p-review-card.reply-card{
padding-left:50px;
}

</style>
</head>
<body>
	<%@include file="../common/top.jsp"%>


	<!-- ===============  breadcrumb area start =============== -->
	<div class="breadcrumb-area-details">
		<div class="container">
			<div class="row">
				<div class="col-lg-12 col-md-12 col-sm-12">
					<div class="breadcrumb-wrap">
						<h2>景点详情</h2>
						<ul class="breadcrumb-links">
							<li><a
								href="${pageContext.request.contextPath}/home/index/index">首页</a>
								<i class="bx bx-chevron-right"></i></li>
							<li>景点详情</li>
						</ul>
					</div>
				</div>
			</div>
		</div>
	</div>
	<!-- ===============  breadcrumb area end =============== -->

	<div class="package-details-wrapper pt-120">
		<div class="container">
			<div class="row">
				<div class="col-lg-8">
					<div class="package-details">
						<div class="package-thumb">
							<img src="${scenic.photo}" alt="">
						</div>
						<div class="package-header">
							<div class="package-title">
								<h3>${scenic.title}</h3>
								<strong><i class="flaticon-arrival"></i>
									${scenic.address} </strong>
							</div>

						</div>
						<div class="p-short-info">
							<div class="single-info">
								<i class="flaticon-clock"></i>
								<div class="info-texts">
									<strong>绝佳观览时间</strong>
									<p>${scenic.departTime}</p>
								</div>
							</div>
							<div class="single-info">
								<i class="flaticon-footprints"></i>
								<div class="info-texts">
									<strong>预计天数</strong>
									<p>${scenic.days}天</p>
								</div>
							</div>
							<div class="single-info">
								<i class="flaticon-traveller"></i>
								<div class="info-texts">
									<strong>人数</strong>
									<p>${scenic.people}</p>
								</div>
							</div>
							<div class="single-info">
								<i class="flaticon-info"></i>
								<div class="info-texts">
									<strong>价格</strong>
									<p>${scenic.price}</p>
								</div>
							</div>
						</div>
						<div class="package-tab">
							<ul class="nav nav-pills" id="pills-tab" role="tablist">
								<li class="nav-item" role="presentation">
									<button class="nav-link active" id="pills-home-tab"
										data-bs-toggle="pill" data-bs-target="#pills-home"
										type="button" role="tab" aria-controls="pills-home"
										aria-selected="true">
										<i class="flaticon-info"></i> 详情
									</button>
								</li>
								<li class="nav-item" role="presentation">
									<button class="nav-link" id="pills-profile-tab"
										data-bs-toggle="pill" data-bs-target="#pills-profile"
										type="button" role="tab" aria-controls="pills-profile"
										aria-selected="false">
										<i class="flaticon-clipboard"></i> 景点攻略
									</button>
								</li>
								<li class="nav-item" role="presentation">
									<button class="nav-link" id="pills-contact-tab"
										data-bs-toggle="pill" data-bs-target="#pills-contact"
										type="button" role="tab" aria-controls="pills-contact"
										aria-selected="false">
										<i class="flaticon-gallery"></i> 图片展览
									</button>
								</li>

							</ul>
							<div class="tab-content p-tab-content" id="pills-tabContent">
								<div class="tab-pane fade show active" id="pills-home"
									role="tabpanel" aria-labelledby="pills-home-tab">
									<div class="row">
										<div class="col-lg-12">
											<div class="tab-content-1">
												<div class="p-overview">
													<h5>详情</h5>
													<p>${scenic.details}</p>
												</div>

												<div class="p-highlight">
													<h5>注意事项</h5>
													<ul>
														<li><i class='bx bx-circle'></i>
															<p>${scenic.noteAttention}</p></li>
													</ul>
												</div>
												<div class="p-rationg">
													<h5>留言评论</h5>

												</div>
												<div class="p-review">
													<ul>
													<c:forEach items="${commentList}" var="comment">
														<li class="p-review-card">
															<div class="p-review-info">
																<div class="p-reviewr-img">
																<c:if test="${comment.tourist.
																photo==null}">
																	<img src="../../resources/home/images/package/pr-1.png"
																		alt="" style="width:75px;height:75px;">
							
																</c:if>
																<c:if test="${comment.tourist.
																photo!=null}">
																	<img src="${comment.tourist.photo}"
																		alt="" style="width:75px;height:75px;">
																</c:if>
																</div>
																<div class="p-reviewer-info">
																	<strong>${comment.tourist.name}</strong>
																	<p><fmt:formatDate value="${comment.updateTime}" type="both"/></p>
																	<ul class="review-star">
																		
																	</ul>
																</div>
															</div>
															<div class="p-review-texts">
																<p>${comment.content}</p>
															</div> 
															<c:if test="${tourist!=null}">
															<c:if test="${comment.tourist.id!=tourist.id}">
																<a href="javascript:void(0);" data-id="${comment.id}" class="r-reply-btn"><i
																class='bx bx-reply'></i> 回复
																</a>
															</c:if>
															</c:if>
														</li>
														<c:forEach items="${comment.scenicReplyList}" var="reply">
														<li class="p-review-card reply-card">
															<div class="p-review-info">
																<div class="p-reviewr-img">
																<c:if test="${reply.tourist.
																photo==null}">
																	<img src="../../resources/home/images/package/pr-1.png"
																		alt="" style="width:75px;height:75px;">
							
																</c:if>
																<c:if test="${reply.tourist.
																photo!=null}">
																	<img src="${reply.tourist.photo}"
																		alt="" style="width:75px;height:75px;">
																</c:if>
																</div>
																<div class="p-reviewer-info">
																	<strong>${reply.tourist.name}&nbsp;回复:${comment.tourist.name}</strong>
																	<p><fmt:formatDate value="${reply.createTime}" type="both"/></p>
																	<ul class="review-star">
																		
																	</ul>
																</div>
															</div>
															<div class="p-review-texts">
																<p>${reply.content}</p>
															</div> 
															<c:if test="${tourist!=null}">
															<c:if test="${reply.tourist.id!=tourist.id}">
																<a href="javascript:void(0);" data-id="${reply.cid}" class="r-reply-btn"><i
																class='bx bx-reply'></i> 回复
																</a>
															</c:if>
															</c:if>
														</li>
														</c:forEach>
													
													</c:forEach>
													
													</ul>
												</div>
												<div class="p-review-input">
													<form id="comment-form">
														<h5>赶快留言评论吧！</h5>
														<div class="row">
														<input name="sid" value="${scenic.id}" type="hidden"/>
															<div class="col-lg-12">
														
																<textarea cols="30" rows="7" name="content" id="comment-content" placeholder="请填写你留言的内容"></textarea>
															</div>
															<div class="col-lg-12">
                                                         	
                                                         	<c:if test="${tourist!=null}">
                                                         	 <input type="button" id="comment-save-btn" value="确定">
                                                         	</c:if>
                                                         	<c:if test="${tourist==null}">
                                                         	 <input type="button" onclick="window.location.href='../../home/index/sign_in'" value="请先去登录">
                                                         	</c:if>
                                                         </div>
													
														
														
														</div>
													</form>
												</div>

											</div>
										</div>
									</div>
								</div>
								<div class="tab-pane fade" id="pills-profile" role="tabpanel"
									aria-labelledby="pills-profile-tab">
									<div class="tab-content-2">
										<div class="row">
											<div class="col-lg-12">
												<div class="p-timeline-overview">
													<h5>详情</h5>
													<p>${scenic.details}</p>
												</div>
												<ul class="p-timeline">
													<c:forEach items="${strategyList}" var="strategy">
														<li>
															<div class="timeline-index">
																<div class="index-circle">
																	<h5>${strategy_index+1}</h5>
																</div>
															</div>
															<div class="timeline-content">
																<h5>${strategy.title}</h5>
																<strong>${strategy.times}</strong>
																<p>${strategy.content}</p>

																<ul>
																	<li>
																	<li><i class="bx bx-check"></i>
																		${strategy.requireds}</li>

																</ul>
															</div>
														</li>

													</c:forEach>



												</ul>
											</div>
										</div>
									</div>
								</div>
								<div class="tab-pane fade" id="pills-contact" role="tabpanel"
									aria-labelledby="pills-contact-tab">
									<div class="tab-contant-3">
										<div class="row">
											<div class="col-lg-8 col-md-8">
												<div class="package-grid-one">
													<c:forEach items="${pictureList}" var="picture">
														<div class="single-grid">

															<a class="g-img-md main-gallary" href="${picture.photo}">
																<img src="${picture.photo}" alt="">
															</a>

														</div>
													</c:forEach>



												</div>

											</div>

										</div>
									</div>
								</div>

							</div>
						</div>
					</div>
				</div>
				<div class="col-lg-4">
					<div class="package-d-sidebar">
						<div class="row">
							<div class="col-lg-12 col-md-6"></div>

							<div class="col-lg-12 col-md-6">
								<div class="p-sidebar-cards mt-40">
									<h5 class="package-d-head">推荐景点</h5>

									<ul class="package-cards">
										<c:forEach items="${scenicList}" var="sc">

											<li class="package-card-sm">
												<div class="p-sm-img">
													<img src="${sc.photo}" alt="">
												</div>
												<div class="package-info">
													<div class="package-date-sm">
														<strong><i class="flaticon-calendar"></i>
															${sc.days}天/${sc.people}人 </strong>
													</div>
													<h3>
														<i class="flaticon-arrival"></i> <a
															href="details?id=${scenic.id}">${sc.title}</a>
													</h3>
													<h5>
														<span>$${scenic.price}</span>预计消费
													</h5>
												</div>
											</li>

										</c:forEach>





									</ul>

								</div>
							</div>

							<div class="col-lg-12 col-md-6">
								<div class="p-sidebar-banner mt-40">
									<img
										src="${pageContext.request.contextPath}/resources/home/images/sidebar-banner.png"
										alt="" class="img-fluid">
									<div class="sidebar-banner-overlay">
										<div class="overlay-content">
											<h3>欢迎参观乡村文化</h3>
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


<!-- Modal -->
<div class="modal fade" id="replyCommentModal" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h5 class="modal-title" id="replyCommentModal">留言回复</h5>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
      </div>
      <div class="modal-body">
      <form id="reply-comment-form">
      <input type="hidden" name="cid" id="edit-cid"/>
      <div class="mb-3">
  <label for="replyComment" class="form-label">回复内容</label>
  <textarea class="form-control"  placeholder="回复内容"  name="content" id="reply-content" rows="3">
  </textarea>
</div>
      
      </form>
    

      </div>
      <div class="modal-footer">
        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">关闭</button>
        <button type="button" id="reply-comment-save-btn" class="btn btn-primary">保存</button>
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
	ajaxRequest('add_scenic_comment','POST',data,function(){
		showSuccessMsg("留言成功",function(){
			window.location.reload();
		});
	})
})


//回复模态框打开
$(".r-reply-btn").click(function(){
	$("#edit-cid").val($(this).attr("data-id"))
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
	ajaxRequest('reply_comment','POST',data,function(result){
		showSuccessMsg("回复评论成功",function(){
			window.location.reload();
		});
	})
	
})

</script>

</body>
</html>