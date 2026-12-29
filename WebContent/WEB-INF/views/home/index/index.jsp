<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<!DOCTYPE html>
<!-- saved from url=(0051)http://demo1.mycodes.net/denglu/HTML5_yonghudenglu/ -->
<html lang="en">
<head>
<title>乡村振兴宣传网站-首页</title>

    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <%@include file="../common/header.jsp"%>

</head>
<body>
 <%@include file="../common/top.jsp"%>
   

    <!-- ===============  Main banner area start =============== -->
    <div class="main-banner">
        <div class="banner-slider owl-carousel">
            <div class="slider-item slider-item-1">
                <div class="container">
                    <div class="slider-content wow fadeInLeft animated" data-wow-delay="300ms" data-wow-duration="1500ms" >
                       
                    </div>
                </div>
            </div>
            <div class="slider-item slider-item-2">
                <div class="container">
                    <div class="slider-content wow fadeInLeft animated" data-wow-delay="300ms" data-wow-duration="1500ms" >
                       
                    </div>
                </div>
            </div>
            <div class="slider-item slider-item-3">
                <div class="container">
                    <div class="slider-content wow fadeInLeft animated" data-wow-delay="300ms" data-wow-duration="1500ms" >
                        
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ===============  Main banner area end =============== -->
<!-- ===============  findfrom area start ============= -->
    <div class="find-form">
          <div class="container">
              <form class="findfrom-wrapper">
                  <div class="row">
                      <div class="col-lg-3">
                          <input type="text" name="title" placeholder="标题" id="search-title">
                      </div>
                      
                      <div class="col-lg-3">
                        <div class="custom-select">
                            <select name="type" id="search-type">
                              <option value="0">风景</option>
                              <option value="1">美食</option>
                            </select>
                          </div>
                      </div>
                      <div class="col-lg-3">
                          <div class="find-btn">
                              <a href="javascript:void(0);" id="search-btn" class="btn-second">
                              <i class='bx bx-search-alt'></i> 搜索</a>
                          </div>
                      </div>
                  </div>
              </form>
          </div>
    </div>
    <!-- ===============  findfrom area end =============== -->
     <!-- ===============  Package  area start =============== -->
    <div class="package-area pt-120">
        <div class="container">
            <div class="row">
                <div class="col-lg-12 col-md-12 col-sm-12">
                    <div class="section-head pb-45">
                        <h5>家乡的风景TOP6</h5>
                        <h2>一起来欣赏我们家乡的风景把</h2>
                    </div>
                </div>
            </div>
            <div class="row">
            <c:forEach items="${scenicList}" var="scenic">
             <div class="col-lg-4 col-md-6 col-sm-6 wow fadeInUp animated" data-wow-duration="1500ms" data-wow-delay="0ms">
                    <div class="package-card">
                        <div class="package-thumb">
                            <img src="${scenic.photo}" style="widht:370px;height:225px;" alt="${scenic.photo}" class="img-fluid">
                        </div>
                         <div class="package-details">
                            <div class="package-info">
                               <h5><span>$${scenic.price}/</span>预计消费</h5>
                                <h5><i class="flaticon-calendar"></i>${scenic.days}天/${scenic.people}人</h5>
                            </div>
                            <h3><i class="flaticon-arrival"></i>
                                 <a href="../../home/scenic/details?id=${scenic.id}">${scenic.title}</a>
                            </h3>
                            <div class="package-rating">
                                <strong>
                                       <i class="bx bxs-star"></i>
                                       <span>绝佳观览月份:${scenic.departTime}</span></strong>
                            </div>
                        </div>
                    </div>
                </div>
            
            </c:forEach>
               
                
            </div>
        </div>
    </div>
     <!-- ===============  Package  area end =============== -->
    

    

 


    <!-- ===============  Blog area start =============== -->
    <div class="blog-area pt-120">
        <div class="container">
            <div class="row">
                <div class="col-lg-12 col-md-12 col-sm-12">
                    <div class="section-head pb-30">
                        <h5>最新通知</h5>
                        <h2>Stay Updated And new post our Blog</h2>
                    </div>
                </div>
            </div>
            <div class="row">
            <c:forEach items="${noticeList}" var="notice">
             <div class="col-lg-4 col-md-6 col-sm-6 wow fadeInLeft animated"  data-wow-duration="1500ms" data-wow-delay="0ms" >
                    <div class="blog-card">
                        <div class="blog-img">
                            <img src="${notice.photo}" alt="${notice.photo}" style="width:370px;height:228px;" class="img-fluid">
                            <div class="blog-date">
                            <i class="flaticon-calendar"></i>
                           <fmt:formatDate value="${notice.createTime}" pattern="yyyy年MM月dd日HH点mm分ss秒" />
                             </div>
                        </div>
                       <div class="blog-details">
                                <div class="blog-info">
                                    <a class="blog-writer" href="#"><i class="flaticon-user"></i>${notice.author}</a>
                                   
                                </div>
                                <a href="../../home/notice/details?id=${notice.id}" class="blog-title">${notice.title }</a>
                                <div class="blog-btn">
                                    <a href="../../home/notice/details?id=${notice.id}" class="btn-common-sm">查看详情</a>
                                </div>
                            </div>
                    </div>
                </div>
            
            
            </c:forEach>
               
               
               
            </div>
        </div>
    </div>
    <!-- ===============  Blog area end =============== -->


   

    <!-- ==============  Footer area start================= -->
   <%@include file="../common/footer.jsp" %>
    
    <script type="text/javascript">
    //搜索按钮操作
    $("#search-btn").click(function(){
    	var type=$("#search-type").val();
    	var title=$("#search-title").val();
    	window.location.href="search?type="+type+"&title="+title;
    })
    
    </script>
</body>
</html>