<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!-- Start Preloader Area -->
<div class="preloader">
	<div class="preloader-wrap">
		<div class="preloader-logo">
			<img src="../../resources/home/images/logo.png" alt=""
				class="img-fluid">
		</div>
		<div class="plane-path">
			<img src="../../resources/home/images/Plane.png" alt=""
				class="animi-plane">
		</div>
	</div>
</div>
<!-- End Preloader Area -->
<!-- =============== Topbar area start =============== -->
<div class="topbar-area">
	<div class="container">
		<div class="row">
			<div class="col-lg-5 col-md-5 tob-contact-row">
				<div class="topbar-contact">
					<ul>
						<li><i class='bx bxs-phone'></i><a href="tel:+00000000000">00000000000</a></li>
						<li><i class='bx bxs-envelope'></i><a href="#"><span
								class="__cf_email__"
								data-cfemail="2f464149406f4a574e425f434a014c4042">[email&#160;]</span></a></li>
					</ul>
				</div>
			</div>
			<div class="col-lg-4 col-md-6 col-sm-6 col-xs-6 col-6">
				<c:if test="${tourist.name!=null}">
					<div ><span style="color: white;">欢迎:${tourist.name}来到乡村振兴平台</span></div>
					</c:if>
			</div>
		</div>

	</div>
</div>
<!-- =============== Topbar area end =============== -->
<!-- ===============  header area start =============== -->
<header>
	<div class="header-area">
		<div class="container">
			<div class="row">

				<div class="col-lg-2 col-md-12 col-sm-12 col-xs-12">
					<div class="navbar-wrap">
						<div class="logo d-flex justify-content-between">
							<a href="${pageContext.request.contextPath}/home/index/index"
								class="navbar-brand"> <img
								src="../../resources/home/images/logo.png" alt=""></a>
						</div>
						<div class="navbar-icons">
							<div class="searchbar-open">
								<i class="flaticon-magnifier"></i>
							</div>
							<div class="user-dropdown-icon">
								<i class="flaticon-user"></i>

								<div class="account-dropdown">
									<ul>
									<c:if test="${tourist==null}">
												<li class="account-el"><i class='bx bx-user-pin'></i> <a
											href="${pageContenxt.request.contextPath}/home/index/sign_up">注册</a></li>
										<li class="account-el"><i class='bx bxs-user-account'></i>
											<a href="${pageContenxt.request.contextPath}/home/index/sign_in">登录</a></li>
									</c:if>
									<c:if test="${tourist!=null}">
									<li class="account-el"><i class='bx bx-extension'></i> <a
											href="${pageContenxt.request.contextPath}/home/profile/profile">个人信息</a></li>
										<li class="account-el"><i class='bx bx-log-in-circle'></i>
											<a href="${pageContenxt.request.contextPath}/home/index/logout">退出</a></li>
									</c:if>
							
									</ul>
								</div>
							</div>
							<div class="mobile-menu d-flex ">
								<div class="top-search-bar m-0 d-block d-xl-none"></div>

								<a href="javascript:void(0)" class="hamburger d-block d-xl-none">
									<span class="h-top"></span> <span class="h-middle"></span> <span
									class="h-bottom"></span>
								</a>
							</div>
						</div>
					</div>
				</div>

				<div class="col-lg-10 col-md-10 col-sm-10 col-xs-10">
					<nav class="main-nav">
						<div class="navber-logo-sm">
							<img src="../../resources/home/images/logo.png" alt=""
								class="img-fluid">
						</div>
						<ul>
							<li class="has-child-menu"><a
								href="${pageContext.request.contextPath}/home/index/index">首页</a>
							</li>
							
							<li class="has-child-menu"><a href="${pageContext.request.contextPath}/home/scenic/list">景点风光</a> 
							<i class="fl flaticon-plus">+</i>
								</li>
								
								<li class="has-child-menu"><a href="${pageContext.request.contextPath}/home/fine_food/list">美食列表</a> 
							<i class="fl flaticon-plus">+</i>
								</li>
								
									
								<li class="has-child-menu"><a href="${pageContext.request.contextPath}/home/hotel/list">酒店列表</a> 
							<i class="fl flaticon-plus">+</i>
								</li>
								
							<li class="has-child-menu"><a href="${pageContext.request.contextPath}/home/notice/list">通知列表</a>
								<i class="fl flaticon-plus">+</i>
								
								</li>
								<li class="has-child-menu"><a href="${pageContext.request.contextPath}/home/video/list">视频列表</a>
								<i class="fl flaticon-plus">+</i>
								</li>
								
							<li class="has-child-menu"><a href="${pageContext.request.contextPath}/home/gallary/list">照片库</a>
								<i class="fl flaticon-plus">+</i>
								</li>
							
						</ul>
						<div class="navbar-icons-2">
							<div class="searchbar-open">
								<i class="flaticon-magnifier"></i>
							</div>
							<div class="user-dropdown-icon">
								<i class="flaticon-user"></i>
								<div class="account-dropdown">
									<ul>
									<c:if test="${tourist.name==null}">
									<li class="account-el"><i class='bx bx-user-pin'></i> <a
											href="${pageContext.request.contextPath}/home/index/sign_up">注册</a>
										</li>
										<li class="account-el"><i class='bx bxs-user-account'></i>
											<a
											href="${pageContext.request.contextPath}/home/index/sign_in">登录</a>
										</li>
									</c:if>
										
										<c:if test="${tourist.name!=null}">
											<li class="account-el"><i class='bx bx-extension'></i> <a
												href="${pageContext.request.contextPath}/home/profile/profile">个人信息</a></li>
											<li class="account-el"><i class='bx bxl-messenger'></i> <a
												href="${pageContext.request.contextPath}/home/profile/my_comment_list">我的评论列表</a></li>
											
											<li class="account-el"><i class='bx bxl-ok-ru'></i> <a
												href="${pageContext.request.contextPath}/home/profile/my_video_list">我的视频列表</a></li>
											
											<li class="account-el"><i class='bx bxl-pocket'></i> <a
												href="${pageContext.request.contextPath}/home/profile/edit_password">修改密码</a></li>
											
											<li class="account-el"><i class='bx bx-log-in-circle'></i>
												<a
												href="${pageContext.request.contextPath}/home/index/logout">退出</a>
											</li>

										</c:if>

									</ul>
								</div>
							</div>
						</div>
						<div class="sidebar-contact">
							<ul>
								<li class="sidebar-single-contact"><i class='bx bxs-phone'></i>
									<a href="tel:+00000000000">00000000000</a></li>
								<li class="sidebar-single-contact"><i
									class='bx bxs-envelope'></i><a
									href="/cdn-cgi/l/email-protection#731a1d151c33160b121e031f165d101c1e"><span
										class="__cf_email__"
										data-cfemail="2f464149406f4a574e425f434a014c4042">[email&#160;]</span></a></li>
							</ul>
						</div>
					</nav>
				</div>
			</div>
		</div>
		<form action="../../home/scenic/list" id="search-scenic-title" method="get">
			<div class="main-searchbar">
				<div class="searchbar-close">
					<i class='bx bx-x'></i>
				</div>
				<input name="title" type="text" placeholder="搜索风景标题">
				<div class="searchbar-icon">
					<i class='bx bx-search'></i>
				</div>
			</div>
		</form>
	</div>
</header>
<!-- ===============  header area end =============== -->

