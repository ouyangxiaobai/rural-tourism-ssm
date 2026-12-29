<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>

<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-我的视频列表</title>

<!-- Required meta tags -->
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<%@include file="../common/header.jsp"%>
<!-- 配置文件 -->
	<script type="text/javascript" src="../../resources/admin/ue/ueditor.config.js"></script>
	<!-- 编辑器源码文件 -->
	<script type="text/javascript" src="../../resources/admin/ue/ueditor.all.js"></script>
</head>
<body>
	<%@include file="../common/top.jsp"%>

	<div class="breadcrumb-area">
		<div class="container">
			<div class="row">
				<div class="col-lg-12 col-md-12 col-sm-12">
					<div class="breadcrumb-wrap">
						<h2>我的视频列表</h2>
						<ul class="breadcrumb-links">
							<li><a
								href="${pageContext.request.contextPath}/home/index/index">首页</a>
								<i class="bx bx-chevron-right"></i></li>
							<li>我的视频列表</li>
						</ul>
					</div>
				</div>
			</div>
		</div>
	</div>


	<div class="contact-wrapper pt-90">

		<div class="container">
			<h3>我的视频列表</h3>
			<button type="button" class="btn btn-outline-success add-video">添加</button>
			<table class="table">
				<thead class="table-dark">
					<tr>
						<th>封面图</th>
						<th>标题</th>
						<th>类型</th>
						<th>视频介绍</th>
						<th>状态</th>
						<th>创建时间</th>
						<th>操作</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach items="${videoList}" var="video">
					<tr>
					<td>
					<img src="${video.photo}"  style="width:200px;height:100px;" class="img-thumbnail" >
					</td>
					<td>
					${video.title}
					</td>
					<td>
					${video.type}
					</td>
					<td>
					${video.introduce}
					</td>
					
					<td>
						<c:if test="${video.status==0}">
						<p class="text-success">显示</p>
						
						
						</c:if>
						<c:if test="${video.status==1}">
						<p class="text-danger">不显示</p>
						</c:if>
					</td>
					<td>
				<fmt:formatDate value="${video.createTime}" type="Date"/>
					</td>
					<td>
						<button type="button" class="btn btn-warning video-edit-btn" data-id="${video.id}">编辑</button>
						   <button type="button" class="btn btn-danger video-del-btn" data-id="${video.id}">删除</button>
						</td>
					</tr>
					
					</c:forEach>

				</tbody>
			</table>

		</div>


	</div>
	<!-- Modal -->
	<div class="modal fade" id="addVideoModal" tabindex="-1"
		aria-labelledby="exampleModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-lg">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="addVideoModal">添加视频信息</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<form id="add-video-form">
					<div class="mb-3">
							<label for="add-title" class="form-label">封面图</label>
							<a href="javascript:void(0);" id="add-images" >
							<img src="../../resources/home/images/breadcrumb-bg.jpg" id="add-view-images" style="width:200px;height:200px;" class="img-thumbnail" alt="../../resources/home/images/breadcrumb-bg.jpg">
							</a>
							<input type="hidden" class="form-control required" tips="请上传封面图" name="photo" id="add-photo" value="" />
						</div>
					<div class="mb-3">
							<label for="add-videoPath" class="form-label">上传视频</label> 
							 <input class="form-control"  type="file" id="add-video-file" onchange="uploadVideo()">
								<input type="hidden" class="form-control required" tips="请上传视频" name="videoPath" value="" id="add-videoPath"/>
						</div>
						<div class="mb-3">
							<label for="add-title" class="form-label">标题</label> <input
								type="text" name="title" class="form-control required" tips="请填写标题"
								id="add-title" placeholder="请填写标题">
						</div>
						<div class="mb-3">
							<label for="add-type" class="form-label">类型</label> <input
								type="text" name="type" class="form-control required" tips="请填写类型"
								id="add-type" placeholder="请填写类型">
						</div>
						
						<div class="mb-3">
							<label for="add-introduce" class="form-label">视频介绍</label> 
							<textarea
							class="form-control required" tips="请填写视频介绍"
								id="add-introduce" name="introduce" placeholder="请填写视频介绍"></textarea>
						</div>
						
						<div class="mb-3">
							<label for="add-content" class="form-label">视频详情</label> 
							<textarea
								id="add-content" name="content" placeholder="请填写视频详情"></textarea>
						</div>
					</form>


				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">关闭</button>
					<button type="button" id="add-video-save-btn"
						class="btn btn-primary">保存</button>
				</div>
			</div>
		</div>
	</div>
	
	
	<!-- Modal -->
	<div class="modal fade" id="editVideoModal" tabindex="-1"
		aria-labelledby="exampleModalLabel" aria-hidden="true">
		<div class="modal-dialog modal-lg">
			<div class="modal-content">
				<div class="modal-header">
					<h5 class="modal-title" id="addVideoModal">编辑视频信息</h5>
					<button type="button" class="btn-close" data-bs-dismiss="modal"
						aria-label="Close"></button>
				</div>
				<div class="modal-body">
					<form id="edit-video-form">
					<input type="hidden" name="id" id="edit-id"/>
					<div class="mb-3">
							<label for="edit-images" class="form-label">封面图</label>
							<a href="javascript:void(0);" id="edit-images" >
							<img src="../../resources/home/images/breadcrumb-bg.jpg" id="edit-view-images" style="width:200px;height:200px;" class="img-thumbnail" alt="../../resources/home/images/breadcrumb-bg.jpg">
							</a>
							<input type="hidden" class="form-control required" tips="请上传封面图" name="photo" id="edit-photo" value="sdsadsa" />
						</div>
					
						<div class="mb-3">
							<label for="edit-title" class="form-label">标题</label> <input
								type="text" name="title" class="form-control required" tips="请填写标题"
								id="edit-title" placeholder="请填写标题">
						</div>
						<div class="mb-3">
							<label for="edit-type" class="form-label">类型</label> <input
								type="text" name="type" class="form-control required" tips="请填写类型"
								id="edit-type" placeholder="请填写类型">
						</div>
						
						<div class="mb-3">
							<label for="edit-introduce" class="form-label">视频介绍</label> 
							<textarea
							class="form-control required" tips="请填写视频介绍"
								id="edit-introduce" name="introduce" placeholder="请填写视频介绍"></textarea>
						</div>
						
						<div class="mb-3">
							<label for="edit-content" class="form-label">视频详情</label> 
							<textarea
								id="edit-content" name="content" placeholder="请填写视频详情"></textarea>
						</div>
						
						<div class="mb-3">
							<label for="edit-status" class="form-label">视频详情</label> 
						<select class="form-control" id="edit-status" name="status">
						<option value="0">显示</option>
						<option value="1">不显示</option>
						</select>
						</div>
					</form>


				</div>
				<div class="modal-footer">
					<button type="button" class="btn btn-secondary"
						data-bs-dismiss="modal">关闭</button>
					<button type="button" id="edit-video-save-btn"
						class="btn btn-primary">保存</button>
				</div>
			</div>
		</div>
	</div>
	<!-- ==============  Footer area start================= -->
	<input type="file" id="photo-file" style="display: none;" onchange="upload()"/>
	<%@include file="../common/footer.jsp"%>
	<script type="text/javascript">
	var ue = UE.getEditor('add-content');
	var ues = UE.getEditor('edit-content');
	
		//添加视频模态框
		$(".add-video").click(function() {
			$("#addVideoModal").modal('show');
		})
		
		//图片上传点击
		$("#add-images").click(function(){
			$("#photo-file").click();
		});
		
		$("#edit-images").click(function(){
			$("#photo-file").click();
		})
		//图片上传操作
		function upload(){
		if($("#photo-file").val() == '')return;
		var formData = new FormData();
		formData.append('photo',document.getElementById('photo-file').files[0]);
		$.ajax({
			url:'${pageContext.request.contextPath}/admin/user/upload_photo',
			type:'post',
			data:formData,
			contentType:false,
			processData:false,
			success:function(data){
				if(data.type == 'success'){
					$("#add-view-images").attr('src',data.filepath);
					$("#add-photo").val(data.filepath);
					$("#edit-view-images").attr('src',data.filepath);
					$("#edit-photo").val(data.filepath);
				}else{
					showWarningMsg(data.msg);
				}
			},
			error:function(data){
				showWarningMsg("上传失败!");
			}
		});
	}
		
		//上传视频
		function uploadVideo(){
			if($("#add-video-file").val() == '')return;
			var formData = new FormData();
			formData.append('video',document.getElementById('add-video-file').files[0]);
			$.ajax({
				url:'${pageContext.request.contextPath}/home/profile/upload_video',
				type:'post',
				data:formData,
				contentType:false,
				processData:false,
				success:function(data){
					if(data.type == 'success'){
						$("#add-videoPath").val(data.filepath);
						
					}else{
						showWarningMsg(data.msg);
					}
				},
				error:function(data){
					showWarningMsg("上传失败!");
				}
			});
		}
		
		//保存视频信息操作
		$("#add-video-save-btn").click(function(){
			if(!checkForm("add-video-form")){
				return ;
			}
			var content=ue.getContent();
			if(content==""){
				showWarningMsg("请填写视频内容");
				return ;
			}
			var data=$("#add-video-form").serialize();
			ajaxRequest('add_video','POST',data,function(){
				showSuccessMsg("添加视频信息成功",function(){
					window.location.reload();
				})
			});
		})
		
		//编辑视频弹出模态框
		$(".video-edit-btn").click(function(){
			var id=$(this).attr("data-id");
			$.get('get_video',{id:id},function(result){
				$("#edit-id").val(result.id);
				$("#edit-title").val(result.title);
				$("#edit-view-images").attr("src",result.photo);
				$("#edit-title").val(result.title);
				$("#edit-type").val(result.type);
				$("#edit-photo").val(result.photo);
				$("#edit-introduce").val(result.introduce);
				ues.setContent(result.content);
				$("#edit-status").val(result.status);
				$("#editVideoModal").modal('show');
			})
			
		})
		
		//编辑视频信息操作
		$("#edit-video-save-btn").click(function(){
			if(!checkForm('edit-video-form')){
				return;
			}
			var content=ues.getContent();
			if(content==""){
				showWarningMsg("请填写视频内容");
				return ;
			}
			var data=$("#edit-video-form").serialize();
			ajaxRequest('edit_video','POST',data,function(){
				showSuccessMsg("编辑视频信息成功",function(){
					window.location.reload();
				})
			});
		})
		
		//删除视频信息
		$(".video-del-btn").click(function(){
			var id=$(this).attr("data-id");
			ajaxRequest('delte_video','POST',{id:id},function(){
				showSuccessMsg("删除视频信息成功",function(){
					window.location.reload();
				})
			});
		})
	</script>
</body>
</html>