<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-景点风光列表</title>
    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <%@include file="../common/header.jsp"%>
	
</head>
<body>
 <%@include file="../common/top.jsp"%>


    
    <!-- ===============  breadcrumb area start =============== -->
    <div class="breadcrumb-area-food">
        <div class="container">
            <div class="row">
           
                <div class="col-lg-12 col-md-12 col-sm-12">
                    <div class="breadcrumb-wrap">
                        <h2>美食列表</h2>
                        <ul class="breadcrumb-links">
                            <li>
                                <a href="${pageContext.request.contextPath}/home/index/index">首页</a>
                                <i class="bx bx-chevron-right"></i>
                            </li>
                            <li>美食列表</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ===============  breadcrumb area end =============== -->
    
    <!-- ===============  Package  area start =============== -->
    <div class="package-area pt-120">
        <div class="container">
            <div class="row">
                <div class="col-lg-12 col-md-12 col-sm-12">
                    <div class="section-head pb-45">
                        <h5>欢迎参观乡村文化</h5>
                        <h2>了解一下我们本地的美食,人间美味!</h2>
                    </div>
                </div>
            </div>
            <div class="row">
            <div>
            <form action="../../home/fine_food/list" method="get">
             <div class="sidebar-searchbox">
                                    <div class="input-group search-box">
                                        <input type="text" name="name" value="${fineFood.name}" class="form-control" placeholder="名称" aria-label="Recipient's username" aria-describedby="button-addon2">
                                        <button class="btn btn-outline-secondary" type="submit"><i class="bx bx-paper-plane"></i></button>
                                    </div>
                                </div>
            </form>
            </div>
             <c:forEach items="${foodList}" var="food">
             <div class="col-lg-4 col-md-6 col-sm-6">
                    <div class="package-card">
                        <div class="package-thumb">
                            <img src="${food.photo}" style="width:416px;height:312px;" alt="" class="img-fluid">
                        </div>
                        <div class="package-details">
                            <div class="package-info">
                                <h5><span>$${food.price}</span>/人</h5>
                                <h5><i class="flaticon-calendar"></i>${food.category}</h5>
                            </div>
                            <h3><i class="flaticon-arrival"></i>
                                <a href="../../home/fine_food/details?id=${food.id}">${food.name}</a>
                            </h3>
                            <div class="package-rating">
                               <strong><i class='bx bxs-star'></i><span>${food.raty}</span> 评分</strong>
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
                      <a href="../../home/fine_food/list?page=${page.page-1}&name=${fineFood.name}"><i class="bx bx-chevron-left"></i></a>
                     </c:if>
                         <a href="../../home/fine_food/list?page=${page.page}&name=${fineFood.name}" class="active">${page.page}</a>
                         <a href="../../home/fine_food/list?page=${page.page+1}&name=${fineFood.name}"><i class="bx bx-chevron-right"></i></a>
                     </div>
                    </div>
            </div>
        </div>
    </div>
     <!-- ===============  Package  area end =============== -->
    
   
        <%@include file="../common/footer.jsp" %>
    
</body>
</html>