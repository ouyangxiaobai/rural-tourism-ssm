	<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-我的留言列表</title>

<!-- Required meta tags -->
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<%@include file="../common/header.jsp"%>

</head>
<body>
	<%@include file="../common/top.jsp"%>

	<div class="breadcrumb-area">
		<div class="container">
			<div class="row">
				<div class="col-lg-12 col-md-12 col-sm-12">
					<div class="breadcrumb-wrap">
						<h2>留言列表</h2>
						<ul class="breadcrumb-links">
							<li><a
								href="${pageContext.request.contextPath}/home/index/index">首页</a>
								<i class="bx bx-chevron-right"></i></li>
							<li>留言列表</li>
						</ul>
					</div>
				</div>
			</div>
		</div>
	</div>


	<div class="contact-wrapper pt-90">

		<div class="container">
		<h3>我的风景留言列表</h3>
			<table class="table">
				<thead class="table-dark">
					<tr>
						<th>风景标题</th>
						<th>风景图片</th>
						<th>留言内容</th>
						<th>留言时间</th>
						<th>操作</th>
					</tr>
				</thead>
				<tbody>
				<c:forEach items="${commentList}" var="comment">
					<tr>
						<td>${comment.scenic.title}</td>
						<td>
						<img alt="" src="${comment.scenic.photo}" style="width:100px;height: 100px;">
						</td>
						<td>${comment.content}</td>
						<td>
							<fmt:formatDate value="${comment.updateTime}" type="both"/>
						</td>
						<td>
						   <button type="button" class="btn btn-danger comment-del" data-id="${comment.id}">删除</button>
						</td>
					</tr>
				
				
				</c:forEach>
					
				</tbody>
			</table>

		</div>
		
		<div class="container">
		<h3>我的美食留言列表</h3>
			<table class="table">
				<thead class="table-dark">
					<tr>
						<th>美食名称</th>
						<th>美食图片</th>
						<th>留言内容</th>
						<th>留言时间</th>
						<th>操作</th>
					</tr>
				</thead>
				<tbody>
				<c:forEach items="${foodCommentList}" var="foodComment">
					<tr>
						<td>${foodComment.fineFood.name}</td>
						<td>
						<img alt="" src="${foodComment.fineFood.photo}" style="width:100px;height: 100px;">
						</td>
						<td>${foodComment.content}</td>
						<td>
							<fmt:formatDate value="${foodComment.updateTime}" type="both"/>
						</td>
						<td>
						   <button type="button" class="btn btn-danger food-comment-del" data-id="${foodComment.id}">删除</button>
						</td>
					</tr>
				
				
				</c:forEach>
					
				</tbody>
			</table>

		</div>
		<div class="container">
		<h3>我的视频留言列表</h3>
			<table class="table">
				<thead class="table-dark">
					<tr>
						<th>视频标题</th>
						<th>视频图片</th>
						<th>留言内容</th>
						<th>留言时间</th>
						<th>操作</th>
					</tr>
				</thead>
				<tbody>
				<c:forEach items="${videoCommentList}" var="videoComment">
					<tr>
						<td>${videoComment.video.title}</td>
						<td>
						<img alt="" src="${videoComment.video.photo}" style="width:100px;height: 100px;">
						</td>
						<td>${videoComment.content}</td>
						<td>
							<fmt:formatDate value="${videoComment.createTime}" type="both"/>
						</td>
						<td>
						   <button type="button" class="btn btn-danger video-comment-del" data-id="${videoComment.id}">删除</button>
						</td>
					</tr>
				
				
				</c:forEach>
					
				</tbody>
			</table>

		</div>
		
			<div class="container">
		<h3>我的酒店评论列表</h3>
			<table class="table">
				<thead class="table-dark">
					<tr>
					<th>名称</th>
						<th>封面图</th>
						<th>留言内容</th>
						<th>留言时间</th>
						<th>操作</th>
					</tr>
				</thead>
				<tbody>
				<c:forEach items="${hotelCommentList}" var="hotelComment">
					<tr>
						<td>${hotelComment.hotel.name}</td>
						<td>
						<img alt="" src="${hotelComment.hotel.photo}" 
						style="width:100px;height: 100px;">
						
						</td>
						<td>${hotelComment.content}</td>
						<td>
							<fmt:formatDate value="${hotelComment.createTime}" type="both"/>
						</td>
						<td>
						   <button type="button" class="btn btn-danger hotel-comment-del" data-id="${hotelComment.id}">删除</button>
						</td>
					</tr>
				
				
				</c:forEach>
					
				</tbody>
			</table>

		</div>
		
	</div>
	<!-- ==============  Footer area start================= -->
	<%@include file="../common/footer.jsp"%>
	<script type="text/javascript">
    
	//删除我的美食留言
	$(".food-comment-del").click(function(){
		var id=$(this).attr("data-id");
		ajaxRequest('food_delete_comment','POST',{id:id},function(){
			showSuccessMsg("删除留言成功",function(){
				window.location.reload();
			});
		});
	})
	//删除我的风景留言
	$(".comment-del").click(function(){
		var id=$(this).attr("data-id");
		ajaxRequest('delete_comment','POST',{id:id},function(){
			showSuccessMsg("删除留言成功",function(){
				window.location.reload();
			});
		});
	})
	//删除我的视频留言
	$(".video-comment-del").click(function(){
		var id=$(this).attr("data-id");
		ajaxRequest('video_delete_comment','POST',{id:id},function(){
			showSuccessMsg("删除留言成功",function(){
				window.location.reload();
			});
		});
	})
	
	
	//删除我的酒店留言
	$(".hotel-comment-del").click(function(){
		var id=$(this).attr("data-id");
		ajaxRequest('hotel_delete_comment','POST',{id:id},function(){
			showSuccessMsg("删除酒店留言成功",function(){
				window.location.reload();
			});
		});
	})
	
	
    </script>
</body>
</html>