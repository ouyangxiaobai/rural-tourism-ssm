<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>  

<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-个人信息</title>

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
                        <h2>个人信息</h2>
                        <ul class="breadcrumb-links">
                            <li>
                                <a href="${pageContext.request.contextPath}/home/index/index">首页</a>
                                <i class="bx bx-chevron-right"></i>
                            </li>
                            <li>个人信息</li>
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
                        <h5 class="contact-d-head">个人信息</h5>
                        <a href="javascript:void(0);" id="edit-upload-image" >
                        <c:if test="${tourists.photo==null}">
                         <img style="width:370px;height:228px;" src="../../resources/home/images/blog/b-1.png"  id="edit-images" class="rounded float-start" alt="...">  
                        </c:if>
                           <c:if test="${tourists.photo!=null}">
                         <img style="width:370px;height:228px;" src="${tourists.photo}"  id="edit-images" class="rounded float-start" alt="...">  
                        </c:if>
                        </a> 
                    </div>
                </div>
                <div class="col-lg-6">
                    <div class="contact-form">
                        <form id="edit-profile-form">
                        <input style="display: none" type="file" id="photo-file"  onchange="upload()"/>
                            <div class="row">
                            <input type="hidden" name="photo" id="edit-photo" value="${tourists.photo}" />
                            <input type="hidden" name="id" id="edit-id" value="${tourists.id}"/>
                                <div class="col-lg-6">
                                    <label for="edit-name" class="col-sm-2 col-form-label">用户名</label>
                                    <input type="text" class="required" id="edit-name" readonly="readonly" value="${tourists.name}" name="name" placeholder="用户名">
                                </div>
                                <div class="col-lg-6">
                                     <label for="edti-phone" class="col-sm-2 col-form-label">手机号</label>
                                    <input type="text" class="required" id="edti-phone" value="${tourists.phone}" name="phone" placeholder="手机号">
                                </div>
                                <div class="col-lg-6">
                                    <label for="edit-email" class="col-sm-2 col-form-label">邮箱</label>
                                    <input type="email" class="required" id="edit-email" value="${tourists.email}" name="email" placeholder="邮箱">
                                </div>
                                <div class="col-lg-6">
                                    <label for="edit-age" class="col-sm-2 col-form-label">年龄</label>
                                    <input type="text"  id="edit-age" name="age" value="${tourists.age}"  placeholder="年龄">
                                </div>
                                
                                <div class="col-lg-6">
                                    <label for="edit-gender" class="col-sm-2 col-form-label">性别</label>
                                    <select id="edit-gender" class="form-control" name="gender"  >
                                    	 <option value="男" selected="selected">男</option>
                                    	  <option value="女" >女</option>
                                    </select>
                                </div>
                                
                                 <div class="col-lg-6">
                                    <label for="edit-realName" class="col-sm-3 col-form-label">真实姓名</label>
                                    <input type="text" id="edit-realName" name="realName" value="${tourists.realName}" placeholder="真实姓名">
                                </div>
                                
                                 <div class="col-lg-6">
                                    <label for="edit-birthday" class="col-sm-2 col-form-label">生日</label>
                                    <input type="date" id="edit-birthday" name="birthday" value="${tourists.birthdays}"  placeholder="生日">
                                </div>
                                
                                <div class="col-lg-12">
                                      <label for="edit-introduce" class="col-sm-2 col-form-label">个人介绍</label>
                              
                                    <textarea cols="30" rows="7" name="introduce" id="edit-introduce" placeholder="个人介绍">${tourists.introduce}</textarea>
                                </div>
                                <div class="col-lg-12">
                                    <input type="button" id="profile-save-btn" value="确认修改">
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
    
    //个人信息保存
    $("#profile-save-btn").click(function(){
    	if(!checkForm("edit-profile-form")){
    		return;
    	}
    	var data=$("#edit-profile-form").serialize();
    	ajaxRequest('edit_profile','POST',data,function(result){
    		showSuccessMsg("修改个人信息成功",function(){
			window.location.reload();
		})		
    	})
    })
    
    
    </script>
</body>
</html>