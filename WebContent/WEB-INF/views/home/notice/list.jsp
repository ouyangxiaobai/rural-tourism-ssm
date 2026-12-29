<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-通知列表</title>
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
                        <h2>通知列表</h2>
                        <ul class="breadcrumb-links">
                            <li>
                                <a href="${pageContext.request.contextPath}/home/index/index">首页</a>
                                <i class="bx bx-chevron-right"></i>
                            </li>
                            <li>通知列表</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ===============  breadcrumb area end =============== -->
    
    <!-- ===============  Blog wrapper area start =============== -->
    <div class="blog-sidebar-wrapper pt-90">
        <div class="container">
           <div class="row">
            <div class="col-lg-8">
                <div class="row">
                <c:forEach items="${noticeList}" var="notice">
                 <div class="col-lg-6 col-md-6 col-sm-6">
                        <div class="blog-card">
                            <div class="blog-img">
                                <img src="${notice.photo}" alt="" class="img-fluid" style="width:416px;height: 278px;">
                                <div class="blog-date"><i class="flaticon-calendar"></i>
                                <fmt:formatDate value="${notice.createTime}" pattern="yyyy年MM月dd日HH点mm分ss秒" />
                               
                                </div>
                            </div>
                            <div class="blog-details">
                                <div class="blog-info">
                                    <a class="blog-writer" href="#"><i class="flaticon-user"></i>${notice.author}</a>
                                   
                                </div>
                                <a href="details?id=${notice.id}" class="blog-title">${notice.title }</a>
                                <div class="blog-btn">
                                    <a href="details?id=${notice.id}" class="btn-common-sm">查看详情</a>
                                </div>
                            </div>
                        </div>
                    </div>
                
                
                </c:forEach>
                   
                   
                 
                </div>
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
            <div class="col-lg-4">
                <div class="blog-sidebar mt-30">
                    <div class="sidebar-searchbox">
                       
                        <form action="list" method="get">
                         <div class="input-group search-box">
                            <input type="text" class="form-control" placeholder="搜索标题"
                               value="${notice.title}" aria-label="Recipient's username" name="title" aria-describedby="button-addon2">
                            <button class="btn btn-outline-secondary" type="submit"
                                id="button-addon2"><i class='bx bx-paper-plane'></i></button>
                                 </div>
                                </form>
                       
                    </div>

                    <div class="row">
                       
                        <div class="col-lg-12 col-md-6">
                           
                        </div>
                    </div>
                    <div class="row">
                        <div class="col-lg-12 col-md-6">
                           
                        </div>
                        <div class="col-lg-12 col-md-6">
                            <div class="sidebar-banner mt-40">
                                <img src="../../resources/home/images/sidebar-banner.png" alt="" class="img-fluid">
                                <div class="sidebar-banner-overlay">
                                    <div class="sidebar-content">
                                        <h3>第一时间了解云南通知</h3>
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