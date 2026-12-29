<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-通知详情</title>
    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <%@include file="../common/header.jsp"%>
	
</head>
<body>
        <%@include file="../common/top.jsp"%>
    
    <!-- ===============  breadcrumb area start =============== -->
    <div class="breadcrumb-area">
        <div class="container">
            <div class="row">
                <div class="col-lg-12 col-md-12 col-sm-12">
                    <div class="breadcrumb-wrap">
                        <h2>通知详情</h2>
                        <ul class="breadcrumb-links">
                            <li>
                                <a href="${pageContext.request.contextPath}/home/index/index">首页</a>
                                <i class="bx bx-chevron-right"></i>
                            </li>
                            <li>通知详情</li>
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
                        <h3>${notice.title}</h3>
                        <div class="blog-info-xl">
                            <a class="blog-writer" href="#">
                            <i class="flaticon-user"></i>
                            ${notice.author}</a>
                        </div>
                    </div>
                    <div class="blog-img-xl">
                        <img src="${notice.photo}" alt="" class="img-fluid">
                        <div class="blog-date"><i class="flaticon-calendar"></i> <fmt:formatDate value="${notice.createTime}" pattern="yyyy年MM月dd日HH点mm分ss秒" /></div>
                    </div>
                    <div class="blog-texts mt-30">
                        <p>
                        ${notice.details}
                        </p>
                        <p class="mt-20"> 
                      
                        </p>
                        <div class="blog-qoute">
                            <i class='bx bxs-quote-right qoute-icon'></i>
                            <strong>  ${notice.summary} </strong>
                        </div>
                        </p>
                    </div>
  
                </div>
            </div>
            <div class="col-lg-4">
                <div class="blog-sidebar">
                    <div class="sidebar-searchbox">
                        
                    </div>

                    <div class="row">
                        <div class="col-lg-12 col-md-6">
                            <div class="blog-categorie mt-40">
                                <h5 class="categorie-head">通知分类</h5>
                                <ul>
                                    <li>
                                    <a href="#">
                                    <i class="bx bxs-chevrons-right"></i>
                                    ${notice.category}</a>
                                    </li>
                                </ul>
                            </div>
                        </div>
                        <div class="col-lg-12 col-md-6">
                            <div class="blog-popular mt-40">
                                <h5 class="categorie-head">推荐通知</h5>
        
                                <ul>
                                <c:forEach items="${findTop5}" var="notice">
                                <li class="blog-card-sm">
                                        <div class="blog-img-sm">
                                            <img src="${notice.photo}" alt="">
                                        </div>
                                        <div class="blog-details-sm">
                                            <a href="${pageContext.request.contextPath}/home/notice/details?id=${notice.id}" class="blog-title-sm">${notice.title}</a>
                                            <div class="blog-info">
                                                <a class="blog-writer" href="#">
                                                    <i class="flaticon-user"></i>
                                                   ${notice.author}
                                                </a>
                                                <a href="#" class="blog-date"> <i class="flaticon-calendar"></i>
                                                <fmt:formatDate value="${notice.createTime}" pattern="yyyy年MM月dd日HH点mm分ss秒" />
                                                
                                                </a>
                                                
                                            </div>
                                        </div>
                                    </li>
                                   
                                
                                </c:forEach>
                                    
                                    
                                </ul>
                            </div>
                        </div>
                    </div>
                    <div class="row">
                        <div class="col-lg-12 col-md-6">
                            
                        </div>
                        <div class="col-lg-12 col-md-6">
                            <div class="sidebar-banner mt-40">
                                <img src="${notice.photo}" alt="" class="img-fluid">
                                <div class="sidebar-banner-overlay">
                                    <div class="sidebar-content">
                                        <h3>${notice.title}</h3>
                                        <div class="sidebar-banner-btn">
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
    </div>
     <!-- ===============  Blog wrapper area end =============== -->
    
 

   
    <%@include file="../common/footer.jsp" %>
    

    
</body>
</html>