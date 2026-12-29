<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!-- ==============  Footer area start================= -->
<div class="footer-area">
	<div class="container">
		<div class="row">
			<div class="col-lg-4 col-md-12">
				<div class="footer-info">
					<div class="footer-logo">
						<img src="../../resources/home/images/logo.png" alt=""
							class="img-fluid">
					</div>
					<p>欢迎游客来参观我们乡村振兴文化！</p>
					<div class="footer-social-icons">
						
						
					</div>
				</div>
			</div>
			<div class="col-lg-8 col-md-12">
				<div class="row">
					<div class="col-lg-5 col-md-5 col-sm-7">
						<div class="footer-links">
							<h5 class="widget-title">联系我们</h5>

							<div class="contact-box">
								<span><i class="bx bx-phone"></i></span>
								<div>
									<a href="tel:+00000000000">+00000000000</a> 
								</div>
							</div>
							<div class="contact-box">
								<span><i class="bx bx-mail-send"></i></span>
								<div>
									<a
										href="#"><span
										class="__cf_email__"
										data-cfemail="ef86818980af8a978e829f838ac18c8082">[email ]</span></a>
									
								</div>
							</div>
							
						</div>
					</div>
					<div class="col-lg-3 col-md-3 col-sm-5">
						<div class="footer-links">
							<h5 class="widget-title">关于我们</h5>
							<div class="category-list">
								<ul>
									<li><a href="../../system/login">前往后台</a></li>
									
								</ul>
							</div>
						</div>
					</div>
					
				</div>
			</div>
		</div>
		<div class="row">
			<div class="col-lg-12">
				<div class="copyrigth-area">
					<p>
						Copyright 2022 <a href="#">乡村振兴</a> | Design By <a href="#">乡村振兴</a>
					</p>
				</div>
			</div>
		</div>

	</div>
</div>
<!-- ==============  Footer area end================= -->

<!--Javascript -->
<script
	src="${pageContext.request.contextPath}/resources/home/js/jquery-3.6.0.min.js"></script>
<script
	src="${pageContext.request.contextPath}/resources/home/js/owl.carousel.min.js"></script>
<script
	src="${pageContext.request.contextPath}/resources/home/js/bootstrap.min.js"></script>
<script
	src="${pageContext.request.contextPath}/resources/home/js/jquery-ui.min.js"></script>
<script
	src="${pageContext.request.contextPath}/resources/home/js/popper.min.js"></script>
<script
	src="${pageContext.request.contextPath}/resources/home/js/jquery.magnific-popup.min.js"></script>
<script
	src="${pageContext.request.contextPath}/resources/home/js/wow.min.js"></script>
<script
	src="${pageContext.request.contextPath}/resources/home/js/typed.js"></script>
<!-- Custom JavaScript -->
<script
	src="${pageContext.request.contextPath}/resources/home/js/main.js"></script>

<script
	src="${pageContext.request.contextPath}/resources/home/js/jquery-confirm.min.js"></script>
<script
	src="${pageContext.request.contextPath}/resources/home/js/common.js"></script>
	
<script type="text/javascript">
var pathname=window.location.pathname;
var url=pathname.split("/");
console.log(url[3]);
$(".has-child-menu").each(function(i,e){
	var href=$(e).find("a").attr("href");
	if(href.indexOf(url[3])!=-1){
		$(e).find("a").addClass("actives");
	}else{
		$(e).find("a").removeClass("actives");
	}
})

//搜索
$(".bx.bx-search").click(function(){
	$("#search-scenic-title").submit();
})
</script>