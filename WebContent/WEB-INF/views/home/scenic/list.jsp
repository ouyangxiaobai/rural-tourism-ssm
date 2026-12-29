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
    <div class="breadcrumb-area">
        <div class="container">
            <div class="row">
                <div class="col-lg-12 col-md-12 col-sm-12">
                    <div class="breadcrumb-wrap">
                        <h2>景点风光列表</h2>
                        <ul class="breadcrumb-links">
                            <li>
                                <a href="${pageContext.request.contextPath}/home/index/index">首页</a>
                                <i class="bx bx-chevron-right"></i>
                            </li>
                            <li>景点风光</li>
                        </ul>
                    </div>
                </div>
            </div>
        </div>
    </div>
    <!-- ===============  breadcrumb area end =============== -->
    
    <!-- ===============  Package  area start =============== -->
    <div class="package-standard-wrapper pt-120">
        <div class="container">
            <div class="row">
                <div class="col-lg-8">
                    <div class="row mb-30">
                        <div class="col-lg-6 col-md-6 col-sm-6">
                            <div class="package-filter">
                                <h5>显示 ${page.page}-${page.rows} of ${total} 结果</h5>
                            </div>
                        </div>
                        
                    </div>
                   <div class="row">
                   <c:forEach items="${scenicList}" var="scenic">
                   <div class="col-lg-12 col-md-12">
                           <div class="package-card-xl">
                               <div class="package-thumb-xl">
                                   <img src="${scenic.photo}" alt="" class="img-fluid">
                               </div>
                               <div class="package-details-xl">
                                   <div class="package-info">
                                       <h5><span>$${scenic.price}/</span>预计消费</h5>
                                       <h5><i class="flaticon-calendar"></i>${scenic.days}天/${scenic.people}人</h5>
                                   </div>
                                   <h3><i class="flaticon-arrival"></i>
                                       <a href="../../home/scenic/details?id=${scenic.id}">${scenic.title}</a>
                                   </h3>
                                   <p>
                                   ${scenic.address}
                                   </p>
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
                   <div class="row">
                    <div class="col-lg-12">
                     <div class="pagination mt-40">
                     <c:if test="${page.page >=2}">
                      <a href="../../home/scenic/list?page=${page.page-1}&title=${scenic.title}"><i class="bx bx-chevron-left"></i></a>
                     </c:if>
                         <a href="../../home/scenic/list?page=${page.page}&title=${scenic.title}" class="active">${page.page}</a>
                         <a href="../../home/scenic/list?page=${page.page+1}&title=${scenic.title}"><i class="bx bx-chevron-right"></i></a>
                     </div>
                    </div>
                </div>
                </div>
                <div class="col-lg-4">
                    <div class="package-sidebar">
                        <div class="row">
                            <div class="col-lg-12 col-md-12">
                                <div class="sidebar-searchbox">
                                    <div class="input-group search-box">
                                        <input type="text" class="form-control" id="search-title" value="${scenic.title}" name="title" placeholder="搜索标题"
                                            aria-label="Recipient's username" aria-describedby="button-addon2">
                                        <button class="btn btn-outline-secondary"
                                         type="button" id="search-title-btn">
                                        <i class='bx bx-paper-plane'></i>
                                        </button>
                                    </div>
                                </div>
                            </div>
                            <div class="col-lg-12 col-md-12">
                                <div class="sidebar-range mt-40">
                                    <h5 class="categorie-head">价格区间</h5>
                                    <div class="dual-range" data-min="20" data-max="1000">
                                        <span class="handle left"></span>
                                        <span class="highlight"></span>
                                        <span class="handle right"></span>
                                    </div>
                                </div>
                            </div>
                            <div class="col-lg-12 col-md-6">
                                <div class="sidebar-duration mt-40">
                                    <h5 class="categorie-head">天数</h5>
        
                                    <div class="durations-option radio-box">
                                        <div class="single-option">
                                            <input type="radio" name="days" value="1" id="duration1" >
                                            <label for="duration1">1天</label>
                                        </div>
                                        <div class="single-option">
                                            <input type="radio" name="days" value="7" id="duration2">
                                            <label for="duration2">7天之内</label>
                                        </div>
                                        <div class="single-option">
                                            <input type="radio" name="days" value="14" id="duration3">
                                        <label for="duration3">14天之内</label>
                                        </div>
                                        <div class="single-option">
                                            <input type="radio" name="days" value="30" id="duration4">
                                            <label for="duration4">30天之内</label>
                                        </div>
                                      
                                    </div>
                                </div>
                            </div>
                         
                            <div class="col-lg-12 col-md-6">
                                <div class="sidebar-banner mt-40">
                                    <img src="${pageContext.request.contextPath}/resources/home/images/sidebar-banner.png" alt="" class="img-fluid">
                                    <div class="sidebar-banner-overlay">
                                        <div class="overlay-content">
                                            <h3>欢迎参观乡村文化</h3>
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
     <!-- ===============  Package  area end =============== -->
    
    

     <!-- ==============  Footer area start================= -->
         <script src="${pageContext.request.contextPath}/resources/home/js/priceSlider.js"></script>
     
   <%@include file="../common/footer.jsp" %>
   <script type="text/javascript">
   //搜索按钮操作
   $("#search-title-btn").click(function(){
	   var title=$("#search-title").val();
	   var min=$(".handle.left").attr("data-value");
	   var max=$(".handle.right").attr("data-value");
		window.location.href="../../home/scenic/list?title="+title+"&min="+min+"&max="+max+"&offset="+${page.offset};
   })
   
   //根据天数查询
   $("input[name='days']").click(function(){
	  var days=$("input[name='days']:checked").val();
	  window.location.href="../../home/scenic/list?days="+days;
   })
   
   $("input[name='days']").each(function(i,e){
	   var cdays=$(e).val();
	   var days=${scenic.days};
	   if(cdays==days){
		   $(e).prop('checked',true);
		   return;
	   }
   })
   
   
   </script>
    
</body>
</html>