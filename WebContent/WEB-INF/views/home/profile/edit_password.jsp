<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>  

<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-修改密码</title>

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
                        <h2>修改密码</h2>
                        <ul class="breadcrumb-links">
                            <li>
                                <a href="${pageContext.request.contextPath}/home/index/index">首页</a>
                                <i class="bx bx-chevron-right"></i>
                            </li>
                            <li>修改密码</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
   <div class="contact-wrapper pt-90">
       
       <div class="container">
        <div class="contact-inputs pt-120">
            <div class="row">
                <div class="col-lg-6">
                    <div class="contact-details">
                        <h5 class="contact-d-head">修改密码</h5>
                     
                    </div>
                </div>
                <div class="col-lg-6">
                    <div class="contact-form">
                        <form id="edit-password-form">
                            <div class="row">
                                <div class="col-lg-12">
                                    <label for="edit-old-password" class="col-sm-2 col-form-label">原密码</label>
                                    <input type="password" class="required" id="edit-old-password"  value="" name="oldPassword" tips="请填写原密码" placeholder="原密码">
                                </div>
                                <div class="col-lg-12">
                                     <label for="edit-new-password" class="col-sm-2 col-form-label">新密码</label>
                                    <input type="password" class="required" id="edit-new-password" value="" name="newPassword" tips="请填写新密码" placeholder="新密码">
                                </div>
                                 <div class="col-lg-12">
                                     <label for="edit-rep-password" class="col-sm-2 col-form-label">确认密码</label>
                                    <input type="password" class="required" id="edit-rep-password" value="" placeholder="确认密码" tips="请填写确认密码">
                                </div>
                         
                                <div class="col-lg-12">
                                    <input type="button" id="edit-password-btn" value="确认修改">
                                </div>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
       </div>
    </div>
   
    <!-- ==============  Footer area start================= -->
   <%@include file="../common/footer.jsp" %>
    <script type="text/javascript">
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
					$("#edit-images").attr('src',data.filepath);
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
    
    //上传头像
    $("#edit-upload-image").click(function(){
    	$("#photo-file").click();
    })
    
    //密码修改保存
    $("#edit-password-btn").click(function(){
    	if(!checkForm("edit-password-form")){
    		return;
    	}
    	var newPassword=$("#edit-new-password").val();
    	var repPassword=$("#edit-rep-password").val();
    	if(newPassword!=repPassword){
    		showWarningMsg("两次密码不一致");
    		return ;
    	}
    	var data=$("#edit-password-form").serialize();
    	ajaxRequest('edit_password','POST',data,function(result){
    		showSuccessMsg("修改密码成功",function(){
			window.location.href="${pageContext.request.contextPath}/home/index/logout";
		})		
    	}) 
    })
    
    
    </script>
</body>
</html>