<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-登录</title>

    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <%@include file="../common/header.jsp"%>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/resources/home/css/style-login.css">
<style type="text/css">
.theme-btn {
  background: #33fd40;
}
.register-section .inner-box .form-inner .forgor-password a {
  color: #33fd40;
}
.text-right {
  text-align: right !important;
}
.register-section .inner-box .form-inner .other-text a {
  color: #33fd40;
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
                        <h2>登录页面</h2>
                        <ul class="breadcrumb-links">
                            <li>
                                <a href="${pageContext.request.contextPath}/home/index/index">首页</a>
                                <i class="bx bx-chevron-right"></i>
                            </li>
                            <li>登录页面</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
  <!-- login-section -->
        <section class="register-section sec-pad">
            <div class="anim-icon">
          
            </div>
            <div class="auto-container">
                <div class="inner-box">
                    <div class="sec-title centred">
                        <p>Sign In</p>
                        <h2>如果还没有账号的话可以注册一个哦！</h2>
                    </div>
                    <div class="form-inner">
                        <h3>登录表单</h3>
                        <form id="login-form" class="register-form">
                            <div class="row clearfix">
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group">
                                        <label>用户名</label>
                                        <input type="text" class="required" name="name" value="" tips="请填写用户名" id="reg-name" placeholder="用户名" >
                                    </div>
                                </div>
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group">
                                        <label>密码</label>
                                        <input type="password" class="required" value="" tips="请填写密码" id="reg-password" name="password"  placeholder="密码">
                                    </div>
                                </div>   
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group">
                                        <label>验证码</label>
                                        
					<input style="width:50%;" type="text" name="cpacha" class="required" tips="请输入验证码" id="cpacha" value="" placeholder="请输入验证码" onfocus="this.placeholder=&#39;&#39;" onblur="this.placeholder=&#39;请输入验证码&#39;">
                                  	<img id="cpacha-img" title="点击切换验证码" style="cursor:pointer;" src="${pageContext.request.contextPath}/system/get_cpacha?vl=4&w=200&h=60&type=loginCpacha" width="110px" height="30px" onclick="changeCpacha()">
                                  
                                    </div>
                                </div>    
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group message-btn">
                                        <button type="button" id="login-form-btn" class="theme-btn">登录</button>
                                    </div>
                                </div>
                                <div class="col-lg-12 col-md-12 col-sm-12 column">
                                    <div class="form-group">
                                        <div class="forgor-password text-right">
                                            <a href="${pageContext.request.contextPath}/home/index/forget_password">忘记密码?</a>
                                        </div>
                                    </div>
                                </div>
                            </div>
                        </form>
                        <div class="other-text">如果还没有账号? <a href="${pageContext.request.contextPath}/home/index/sign_up">注册</a></div>
                    </div>
                </div>
            </div>
        </section>
        <!-- login-section end -->

   

    <!-- ==============  Footer area start================= -->
   <%@include file="../common/footer.jsp" %>
    <script type="text/javascript">
    $("#login-form-btn").click(function(){
    	if(!checkForm('login-form')){
    		return;
    	}
    	var data=$("#login-form").serialize();
    	ajaxRequest('${pageContext.request.contextPath}/home/index/sign_in','POST',data,function(){
    		showSuccessMsg("登录成功",function(){
    			window.location.href="${pageContext.request.contextPath}/home/index/index";
    		});
    	})
    });
    
    function changeCpacha(){
		$("#cpacha-img").attr("src",'${pageContext.request.contextPath}/system/get_cpacha?vl=4&w=200&h=60&type=loginCpacha&t=' + new Date().getTime());
	}
    </script>
</body>
</html>