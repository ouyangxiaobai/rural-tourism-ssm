<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-视频列表</title>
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
                        <h2>视频列表</h2>
                        <ul class="breadcrumb-links">
                            <li>
                                <a href="${pageContext.request.contextPath}/home/index/index">首页</a>
                                <i class="bx bx-chevron-right"></i>
                            </li>
                            <li>视频列表</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ===============  breadcrumb area end =============== -->
    
    <!-- ===============  About wrapper area start =============== -->
    <div class="about-wrapper mt-120">
        <div class="container">
        <c:forEach items="${videoList}" var="video">
        <div class="row">
                <div class="col-lg-7 col-md-12">
                    <div class="about-wrapper-left">
                        <div class="about-img wow fadeInLeft animated" data-wow-delay="0ms" data-wow-duration="1500ms">
                            <img src="${video.photo}" alt="${video.photo}" class="img-fluid">
                        </div>
                        <div class="about-video wow fadeInUp animated" data-wow-delay="300ms" data-wow-duration="1500ms"> 
                             <img src="${video.photo}" alt="${video.photo}" class="img-fluid">
                             <a class="video-icon" href="${video.videoPath}"><i class="flaticon-play-button-arrowhead"></i>
                             </a>
                        </div>
                    </div>
                </div>
                <div class="col-lg-5 col-md-12">
                    <div class="about-wrapper-right section-head head-left">
                        <h5>${video.type}</h5>
                        <h2>${video.title}</h2>
                        <p>${video.introduce}</p>

                        <ul class="about-list">
                            <li><i class="flaticon-double-checking"></i>${video.tourist.name}</li>
                          	
                        </ul>
                        <div class="about-wrapper-btn">
                            <a href="details?id=${video.id}" class="btn-common">查看详情</a>
                        </div>
                    </div>
                </div>
            </div>
        
        
        </c:forEach>
             <div class="row">
                    <div class="col-lg-12">
                     <div class="pagination mt-40">
                     <c:if test="${page.page >=2}">
                      <a href="list?page=${page.page-1}"><i class="bx bx-chevron-left"></i></a>
                     </c:if>
                         <a href="list?page=${page.page}" class="active">${page.page}</a>
                         <a href="list?page=${page.page+1}"><i class="bx bx-chevron-right"></i></a>
                     </div>
                    </div>
                </div>
        </div>
    </div>
    <!-- ===============  About wrapper area end =============== -->


   <%@include file="../common/footer.jsp"%>
</body>
</html>