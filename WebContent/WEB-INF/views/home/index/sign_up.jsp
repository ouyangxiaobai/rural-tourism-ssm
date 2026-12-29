<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-注册</title>

    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <%@include file="../common/header.jsp"%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/home/css/style-login.css">
<style type="text/css">
.theme-btn {
  background: #33fd40;
}

</style>
</head>
<body>
<%@include file="../common/top.jsp"%>
  
    <div class="breadcrumb-area">
        <div class="container">
            <div class="row">
                <div class="col-lg-12 col-md-12 col-sm-12">
                    <div class="breadcrumb-wrap">
                        <h2>注册页面</h2>
                        <ul class="breadcrumb-links">
                            <li>
                                <a href="${pageContext.request.contextPath}/home/index/index">首页</a>
                                <i class="bx bx-chevron-right"></i>
                            </li>
                            <li>注册页面</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
  <!-- register-section -->
        <section class="register-section sec-pad">
            <div class="anim-icon">
          
            </div>
            <div class="auto-container">
                <div class="inner-box">
                    <div class="sec-title centred">
                        <p>Sign Up</p>
                        <h2>如果还没有账号的话可以注册一个哦！</h2>
                    </div>
                    <div class="form-inner">
                        <h3>注册表单</h3>
                   
                        <form id="register-form" class="register-form">
                            <div class="row clearfix">
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group">
                                        <label>用户名</label>
                                        <input type="text" class="required" name="name" tips="请填写用户名" id="reg-name" placeholder="用户名" >
                                    </div>
                                </div>
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group">
                                        <label>手机号</label>
                                        <input type="text" class="required" name="phone"  tips="请填写手机号"  placeholder="手机号">
                                    </div>
                                </div>
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group">
                                        <label>邮箱</label>
                                        <input type="email" class="required" name="email" tips="请填写邮箱" placeholder="邮箱">
                                    </div>
                                </div>
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group">
                                        <label>密码</label>
                                        <input type="password" class="required" tips="请填写密码" id="reg-password" name="password"  placeholder="密码">
                                    </div>
                                </div>
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group">
                                        <label>确认密码</label>
                                        <input type="password" class="required" tips="请填写确认密码" placeholder="确认密码" id="reg-repassword">
                                    </div>
                                </div>
                                
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group message-btn">
                                        <button type="button" id="register-form-btn" class="theme-btn">注册</button>
                                    </div>
                                </div>
                            </div>
                        </form>
                        <div class="other-text">已经有账号了? <a href="${pageContext.request.contextPath}/home/index/sign_in">登录</a></div>
                    </div>
                </div>
            </div>
        </section>
        <!-- register-section end -->

   

    <!-- ==============  Footer area start================= -->
   <%@include file="../common/footer.jsp" %>
    <script type="text/javascript">
    $("#register-form-btn").click(function(){
    	if(!checkForm('register-form')){
    		return;
    	}
    	var password=$("#reg-password").val();
    	var repassword=$("#reg-repassword").val();
    	if(password!=repassword){
    		showWarningMsg("两次密码不一致");
    		return;
    	}
    	var data=$("#register-form").serialize();
    	ajaxRequest('${pageContext.request.contextPath}/home/index/sign_up','POST',data,function(){
    		showSuccessMsg("注册成功",function(){
    			window.location.href="${pageContext.request.contextPath}/home/index/sign_in";
    		});
    	})
    });
    </script>
</body>
</html>