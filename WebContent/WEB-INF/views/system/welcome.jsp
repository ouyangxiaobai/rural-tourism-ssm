<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>欢迎页面</title>
</head>
<body>
<div title="欢迎使用" style="padding:20px;overflow:hidden; color:red; " >
	<%--<c:if test="${ylrc_auth == null || ylrc_auth lt 1 }">--%>
	<%--<div style="border:1px dashed red;border-radisu:5px;padding:0px 5px;" id="show-copyright">--%>
		<%--<p>--%>
			<%--<h1 style="color:red;border-bottom: 1px solid #95B8E7;padding-bottom:15px;">【旅游景点】官网：<a href="#" target="_blank">#</a></h1>--%>
		<%--</p>--%>
		<%--<p>--%>
			<%--<h1 style="color:red;border-bottom: 1px solid #95B8E7;padding-bottom:15px;">本系统由【旅游景点】发布，请认准官网获取，官网获取的正版源码提供免费更新升级！</h1>--%>
		<%--</p>--%>
		<%--<p>--%>
			<%--<a href="javascript:void(0)" id="order-auth-btn" onClick="checkOrder()" class="easyui-linkbutton" data-options="iconCls:'icon-remove'">点我去除广告</a>--%>
		<%--</p>--%>
	<%--</div>--%>
	<%--</c:if>--%>
	<p style="font-size: 50px; line-height: 60px; height: 60px;">${admin.username}</p>
	<p style="font-size: 25px; line-height: 30px; height: 30px;">欢迎使用ssm框架管理系统</p>
  	<p>开发人员：【旅游景点】${ylrc_auth}</p>
  	<p>开发周期：2022/04/12 --- 2022/04/22（共计10天）</p>
  	<hr />
  	<h2>系统环境</h2>
  	<p>系统环境：Windows</p>
	<p>开发工具：Eclipse</p>
	<p>Java版本：JDK 1.8</p>
	<p>服务器：tomcat 7.0</p>
	<p>数据库：MySQL 5.7</p>
	<p>系统采用技术： spring+springMVC+mybaits+EasyUI+jQuery+Ajax+面向接口编程</p>
</div>
<!-- 验证窗口 -->
<div id="auth-order-dialog" class="easyui-dialog" data-options="closed:true,iconCls:'icon-save',modal:true,title:'订单验证',buttons:[{text:'提交验证',iconCls: 'icon-ok',handler:submitAuth}]" style="width:450px; padding:10px;">
	<form id="auth-order-form" method="post">
        <table>
           <tr>
                <td width="60" align="right">订单编号:</td>
                <td><input type="text" id="orderSn" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写订单编号！'" /></td>
            </tr>
           <tr>
                <td width="60" align="right">订单手机:</td>
                <td><input type="text" id="phone" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写手机号！'" /></td>
            </tr>
            
        </table>
    </form>
</div>
<script type="text/javascript">
function checkOrder(){
	$('#auth-order-dialog').dialog({
		closed: false,
		modal:true
    });
}
function submitAuth(){
	var orderSn = $('#orderSn').val();
    if(!orderSn){
    	$.messager.alert("消息提醒","请输入订单编号!","warning");
        return false;
    }
    var phone = $('#phone').val();
    if(!phone){
    	$.messager.alert("消息提醒","请输入订单手机号!","warning");
    	return false;
    }
    ajaxRequest('../order_auth/auth','post',{orderSn:orderSn,phone:phone},function(){
    	$.messager.alert("消息提醒","验证成功!","info");
    	window.location.reload();
    });
}
//统一ajax请求
function ajaxRequest(url,requestType,data,callback){
	$.ajax({
		url:url,
		type:requestType,
		data:data,
		dataType:'json',
		success:function(rst){
			if(rst.type == 'success'){
				callback(rst);
			}else{
				$.messager.alert("消息提醒",rst.msg,"warning");;
			}
		},
		error:function(data){
			alert('网络错误!');
		}
	});
}
$(document).ready(function(){
	$(".order-auth-btn").click(function(){
		$.confirm({
	        title: '订单验证提示',
	        content: '' +
	        '<form action="" class="formName">' +
	        '<div class="form-group">' +
	        '<input type="text" placeholder="请输入订单编号" class="orderSn form-control "  /><br/>' +
	        '<input type="text" placeholder="请输入订单手机" class="phone form-control easyui-validatebox"  />' +
	        '</div>' +
	        '</form>',
	        buttons: {
	            formSubmit: {
	                text: '提交',
	                btnClass: 'btn-blue',
	                action: function () {
	                    
	                    
	                    return false;
	                }
	            },
	            cancel: {
	                text: '取消'
	            },
	        },
	        onContentReady: function () {
	            var jc = this;
	            this.$content.find('form').on('submit', function (e) {
	                e.preventDefault();
	                jc.$$formSubmit.trigger('click');
	            });
	        }
	    });
	});
	
});
</script>
</body>
</html>