<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
 <%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>  

<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-照片库列表</title>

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
                        <h2>照片库</h2>
                        <ul class="breadcrumb-links">
                            <li>
                                <a href="${pageContext.request.contextPath}/home/index/index">首页</a>
                                <i class="bx bx-chevron-right"></i>
                            </li>
                            <li>照片库</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ===============  breadcrumb area end =============== -->
    
     <!-- ===============  gallary wrapper start =============== -->

     <!-- ===============  gallary wrapper end =============== -->
    <div class="gallary-wrapper pt-120">
        <div class="container">
            <div class="row">
                <div class="col-lg-12">
                    <div class="gallary-colom-one">
                        <c:forEach items="${gallaryList}" var="gallary">
                        <a class="img-sm-1 main-gallary" href="${gallary.photo}">
                               <img src="${gallary.photo}" alt="gallary-img" style="width:320px;height:300px;">
                            </a>
                           
                        </c:forEach>
                     
                    </div>
                </div>
          
            </div>
        </div>
    </div>
    
   
   <%@include file="../common/footer.jsp" %>
</body>
</html>