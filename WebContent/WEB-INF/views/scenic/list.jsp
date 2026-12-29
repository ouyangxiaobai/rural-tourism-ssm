<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@include file="../common/header.jsp"%>
<!-- 配置文件 -->
	<script type="text/javascript" src="../../resources/admin/ue/ueditor.config.js"></script>
	<!-- 编辑器源码文件 -->
	<script type="text/javascript" src="../../resources/admin/ue/ueditor.all.js"></script>
<div class="easyui-layout" data-options="fit:true">
    <!-- Begin of toolbar -->
    <div id="wu-toolbar">
        <div class="wu-toolbar-button">
            <%@include file="../common/menus.jsp"%>
        </div>
        <div class="wu-toolbar-search">
            <label>标题:</label><input id="search-title" class="wu-text" style="width:100px">
            <a href="#" id="search-btn" class="easyui-linkbutton" iconCls="icon-search">搜索</a>
        </div>
    </div>
    <!-- End of toolbar -->
    <table id="data-datagrid" class="easyui-datagrid" toolbar="#wu-toolbar"></table>
</div>
<!-- Begin of easyui-dialog -->
<div id="add-dialog" class="easyui-dialog" data-options="closed:true,iconCls:'icon-tag-blue'" style="width:700px;height:500px;padding:10px;">
	<form id="add-form" method="post">
        <table>
            <tr>
                <td width="60" align="right">封面图预览:</td>
                <td valign="middle">
                	<img id="preview-photo" style="float:left;" src="/RuralVitalizationManager/resources/admin/easyui/images/user_photo.jpg" width="200px">
                	<a style="float:left;margin-top:40px;" href="javascript:void(0)" class="easyui-linkbutton" iconCls="icon-upload" onclick="uploadPhoto()" plain="true">上传图片</a>
                </td>
            </tr>
            <tr>
                <td width="60" align="right">封面图:</td>
                <td><input type="text" id="add-photo" name="photo" value="/RuralVitalizationManager/resources/admin/easyui/images/user_photo.jpg" readonly="readonly" class="wu-text " /></td>
            </tr>
            <tr>
                <td width="60" align="right">标题:</td>
                <td><input type="text" name="title" placeholder="请填写标题" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写标题'" /></td>
            </tr>
            <tr>
                <td width="60" align="right">类型:</td>
                <td><input type="text" name="type" placeholder="请填写类型"  class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写类型'" /></td>
            </tr>
           <tr>
                <td width="60" align="right">预计花费:</td>
                <td><input type="text" name="price" placeholder="请填写预计花费" class="wu-text easyui-numberbox easyui-validatebox" data-options="required:true,min:1,precision:0, missingMessage:'请填写预计花费'" /></td>
            </tr>
            
            <tr>
                <td width="60" align="right">人数:</td>
                <td><input type="text" name="people" placeholder="请填写人数"  class="wu-text easyui-numberbox easyui-validatebox" data-options="required:true,min:1,precision:0, missingMessage:'请填写人数'" /></td>
            </tr>
              <tr>
                <td width="60" align="right">绝佳观景时间:</td>
                <td><input type="text" name="departTime" placeholder="请填写绝佳观景时间" class="wu-text  easyui-validatebox" data-options="required:true,min:1,precision:0, missingMessage:'请填写绝佳观景时间'" /></td>
            </tr>
            
              <tr>
                <td width="60" align="right">所在地址:</td>
                <td><input type="text" name="address" placeholder="请填写所在地址"  class="wu-text easyui-validatebox" data-options="required:true,min:1,precision:0, missingMessage:'请填写所在地址'" /></td>
            </tr>
            
             <tr>
                <td width="60" align="right">预计天数:</td>
                <td><input type="text" name="days" placeholder="请填写预计天数" class="wu-text easyui-numberbox easyui-validatebox" data-options="required:true,min:1,precision:0, missingMessage:'请填写预计天数'" /></td>
            </tr>
            
             <tr>
                <td width="60" align="right">注意事项:</td>
                <td>
                <textarea rows="5" placeholder="请填写注意事项" style="height:50px;width:572px;" cols="5" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写注意事项'" name="noteAttention"></textarea>
                </td>
            </tr>
             <tr>
                <td width="60" align="right">景点详情:</td>
                <td>
                <textarea rows="5" placeholder="请填写景点详情" style="height:100px;width:572px;" id="add-details" cols="5" name="details"></textarea>
                </td>
            </tr>
            
     
        </table>
    </form>
</div>
<!-- 修改窗口 -->
<div id="edit-dialog" class="easyui-dialog" data-options="closed:true,iconCls:'icon-tag-blue'"  style="width:700px;height:500px;padding:10px;">
	<form id="edit-form" method="post">
        <input type="hidden" name="id" id="edit-id">
         <table>
            <tr>
                <td width="60" align="right">封面图预览:</td>
                <td valign="middle">
                	<img id="edit-preview-photo" style="float:left;" src="/RuralVitalizationManager/resources/admin/easyui/images/user_photo.jpg" width="200px">
                	<a style="float:left;margin-top:40px;" href="javascript:void(0)" class="easyui-linkbutton" iconCls="icon-upload" onclick="uploadPhoto()" plain="true">上传图片</a>
                </td>
            </tr>
            <tr>
                <td width="60" align="right">封面图:</td>
                <td><input type="text" id="edit-photo" name="photo" value="/RuralVitalizationManager/resources/admin/easyui/images/user_photo.jpg" readonly="readonly" class="wu-text " /></td>
            </tr>
            <tr>
                <td width="60" align="right">标题:</td>
                <td><input type="text" id="edit-title" name="title" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写标题'" /></td>
            </tr>
            <tr>
                <td width="60" align="right">类型:</td>
                <td><input type="text" id="edit-type" name="type" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写类型'" /></td>
            </tr>
           <tr>
                <td width="60" align="right">预计花费:</td>
                <td><input type="text" id="edit-price" name="price" class="wu-text easyui-numberbox easyui-validatebox" data-options="required:true,min:1,precision:0, missingMessage:'请填写预计花费'" /></td>
            </tr>
            
            <tr>
                <td width="60" align="right">人数:</td>
                <td><input type="text" id="edit-people" name="people" class="wu-text easyui-numberbox easyui-validatebox" data-options="required:true,min:1,precision:0, missingMessage:'请填写人数'" /></td>
            </tr>
              <tr>
                <td width="60" align="right">绝佳观景时间:</td>
                <td><input type="text" id="edit-departTime" name="departTime" class="wu-text  easyui-validatebox" data-options="required:true,min:1,precision:0, missingMessage:'请填写绝佳观景时间'" /></td>
            </tr>
            
              <tr>
                <td width="60" align="right">所在地址:</td>
                <td><input type="text" id="edit-address" name="address" class="wu-text  easyui-validatebox" data-options="required:true,min:1,precision:0, missingMessage:'请填写所在地址'" /></td>
            </tr>
            
             <tr>
                <td width="60" align="right">预计天数:</td>
                <td><input type="text" id="edit-days" name="days" class="wu-text easyui-numberbox easyui-validatebox" data-options="required:true,min:1,precision:0, missingMessage:'请填写预计天数'" /></td>
            </tr>
            
             <tr>
                <td width="60" align="right">注意事项:</td>
                <td>
                <textarea rows="5" id="edit-noteAttention" style="height:100px;width:572px;" cols="5" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写注意事项'" name="noteAttention"></textarea>
                </td>
            </tr>
             <tr>
                <td width="60" align="right">项目详情:</td>
                <td>
                <textarea rows="5" id="edit-details" style="height:100px;width:572px;"  cols="5" name="details"></textarea>
                </td>
            </tr>
            
     
        </table>
    </form>
</div>


<!-- 添加攻略窗口 -->
<div id="strategy-dialog" class="easyui-dialog" data-options="closed:true,iconCls:'icon-tag-blue'"  style="width:700px;height:500px;padding:10px;">
		<table id="strategy-dategrid" class="easyui-datagrid" title="景点攻略列表" style="width:600px;height:400px"
			data-options="rownumbers:true,singleSelect:true,url:'${pageContext.request.contextPath}/admin/strategy/list',method:'post',toolbar:strategyToolbar">
		<thead>
			<tr>
				<th data-options="field:'title',width:150">标题</th>
				<th data-options="field:'times',width:150">时间</th>
				<th data-options="field:'requireds',width:150,align:'right'">要求</th>
				<th data-options="field:'content',width:150,align:'right'">内容</th>
			</tr>
		</thead>
	</table>
</div>


<!-- 添加图片窗口 -->
<div id="gall-dialog" class="easyui-dialog" data-options="closed:true,iconCls:'icon-tag-blue'"  style="width:700px;height:500px;padding:10px;">
		<table id="gall-dategrid" class="easyui-datagrid" title="图片列表" style="width:600px;height:400px"
			data-options="rownumbers:true,singleSelect:true,url:'${pageContext.request.contextPath}/admin/gall/list',method:'post',toolbar:gallToolbar">
		<thead>
			<tr>
			<th data-options="field:'photo',width:200,formatter:function(value,e,i){
			return '<img src='+value+' style=width:200px;height:100px; >'
			}">图片</th>	
			<th data-options="field:'title',width:200">标题</th>
			</tr>
		</thead>
	</table>
</div>
<div id="add-strategy-dialog" class="easyui-dialog" data-options="closed:true,iconCls:'icon-tag-blue'"  style="width:500px;height:300px;padding:10px;">
<form id="add-strategy-form" method="post">
        <input type="hidden" name="sid" id="add-sid">
         <table>
            <tr>
                <td width="60" align="right">标题:</td>
                <td><input type="text" id="add-s-title" name="title" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写标题'" /></td>
            </tr>
             <tr>
                <td width="60" align="right">时间:</td>
                <td><input type="text" id="add-s-times" name="times" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写时间'" /></td>
            </tr>
              <tr>
                <td width="60" align="right">要求:</td>
                <td><input type="text" id="add-s-requireds" name="requireds" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写要求'" /></td>
            </tr>
              <tr>
                <td width="60" align="right">内容:</td>
                <td>
                <textarea name="content" id="add-s-content"  style="height:100px;width:572px;" rows="5" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写内容'"></textarea>
                </td>
            </tr>
     
        </table>
    </form>
</div>

<div id="edit-strategy-dialog" class="easyui-dialog" data-options="closed:true,iconCls:'icon-tag-blue'"  style="width:500px;height:300px;padding:10px;">
<form id="edit-strategy-form" method="post">
		<input type="hidden" name="id" id="edit-s-id"/>
        <input type="hidden" name="sid" id="edit-sid">
         <table>
            <tr>
                <td width="60" align="right">标题:</td>
                <td><input type="text" id="edit-s-title" name="title" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写标题'" /></td>
            </tr>
             <tr>
                <td width="60" align="right">时间:</td>
                <td><input type="text" id="edit-s-times" name="times" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写时间'" /></td>
            </tr>
              <tr>
                <td width="60" align="right">要求:</td>
                <td><input type="text" id="edit-s-requireds" name="requireds" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写要求'" /></td>
            </tr>
              <tr>
                <td width="60" align="right">内容:</td>
                <td>
                <textarea name="content" id="edit-s-content"  style="height:100px;width:572px;" rows="5" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写内容'"></textarea>
                </td>
            </tr>
     
        </table>
    </form>
</div>


<!--景点图片添加 -->
<div id="add-gall-dialog" class="easyui-dialog" data-options="closed:true,iconCls:'icon-tag-blue'"  style="width:500px;height:300px;padding:10px;">
<form id="add-gall-form" method="post">
        <input type="hidden" name="sid" id="add-g-sid">
         <table>
         <tr>
                <td width="60" align="right">图片预览:</td>
                <td valign="middle">
                	<img id="add-gall-preview-photo" style="float:left;" src="/RuralVitalizationManager/resources/admin/easyui/images/user_photo.jpg" width="200px">
                	<a style="float:left;margin-top:40px;" href="javascript:void(0)" class="easyui-linkbutton" iconCls="icon-upload" onclick="uploadPhoto()" plain="true">上传图片</a>
                </td>
            </tr>
            <tr>
                <td width="60" align="right">封面图:</td>
                <td><input type="text" id="add-gall-photo" name="photo" value="/RuralVitalizationManager/resources/admin/easyui/images/user_photo.jpg" readonly="readonly" class="wu-text " /></td>
            </tr>
            <tr>
                <td width="60" align="right">标题:</td>
                <td><input type="text" id="add-g-title" name="title" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写标题'" /></td>
            </tr>
           
                
        </table>
    </form>
</div>

<!--景点图片编辑 -->
<div id="edit-gall-dialog" class="easyui-dialog" data-options="closed:true,iconCls:'icon-tag-blue'"  style="width:500px;height:300px;padding:10px;">
<form id="edit-gall-form" method="post">
		<input type="hidden" name="id" id="edit-g-id"/>
        <input type="hidden" name="sid" id="edit-g-sid">
         <table>
         <tr>
                <td width="60" align="right">图片预览:</td>
                <td valign="middle">
                	<img id="edit-gall-preview-photo" style="float:left;" src="/RuralVitalizationManager/resources/admin/easyui/images/user_photo.jpg" width="200px">
                	<a style="float:left;margin-top:40px;" href="javascript:void(0)" class="easyui-linkbutton" iconCls="icon-upload" onclick="uploadPhoto()" plain="true">上传图片</a>
                </td>
            </tr>
            <tr>
                <td width="60" align="right">封面图:</td>
                <td><input type="text" id="edit-gall-photo" name="photo" value="/RuralVitalizationManager/resources/admin/easyui/images/user_photo.jpg" readonly="readonly" class="wu-text " /></td>
            </tr>
            <tr>
                <td width="60" align="right">标题:</td>
                <td><input type="text" id="edit-g-title" name="title" class="wu-text easyui-validatebox" data-options="required:true, missingMessage:'请填写标题'" /></td>
            </tr>
           
                
        </table>
    </form>
</div>
<div id="process-dialog" class="easyui-dialog" data-options="closed:true,iconCls:'icon-upload',title:'正在上传图片'" style="width:450px; padding:10px;">
<div id="p" class="easyui-progressbar" style="width:400px;" data-options="text:'正在上传中...'"></div>
</div>
<input type="file" id="photo-file" style="display:none;" onchange="upload()">
<%@include file="../common/footer.jsp"%>

<!-- End of easyui-dialog -->
<script type="text/javascript">
//实例化编辑器
var ue = UE.getEditor('add-details');
var ues = UE.getEditor('edit-details');

	//上传图片
	function start(){
			var value = $('#p').progressbar('getValue');
			if (value < 100){
				value += Math.floor(Math.random() * 10);
				$('#p').progressbar('setValue', value);
			}else{
				$('#p').progressbar('setValue',0)
			}
	};
	function upload(){
		if($("#photo-file").val() == '')return;
		var formData = new FormData();
		formData.append('photo',document.getElementById('photo-file').files[0]);
		$("#process-dialog").dialog('open');
		var interval = setInterval(start,200);
		$.ajax({
			url:'${pageContext.request.contextPath}/admin/user/upload_photo',
			type:'post',
			data:formData,
			contentType:false,
			processData:false,
			success:function(data){
				clearInterval(interval);
				$("#process-dialog").dialog('close');
				if(data.type == 'success'){
					$("#preview-photo").attr('src',data.filepath);
					$("#add-photo").val(data.filepath);
					
					$("#edit-preview-photo").attr('src',data.filepath);
					$("#edit-photo").val(data.filepath);
					$("#add-gall-preview-photo").attr("src",data.filepath);
					$("#add-gall-photo").val(data.filepath);
					$("#edit-gall-preview-photo").attr("src",data.filepath);
					$("#edit-gall-photo").val(data.filepath);
				}else{
					$.messager.alert("消息提醒",data.msg,"warning");
				}
			},
			error:function(data){
				clearInterval(interval);
				$("#process-dialog").dialog('close');
				$.messager.alert("消息提醒","上传失败!","warning");
			}
		});
	}
	
	function uploadPhoto(){
		$("#photo-file").click();
	}
	
	//添加攻略信息
	function addStrategys(){
		var validate = $("#add-strategy-form").form("validate");
		if(!validate){
			$.messager.alert("消息提醒","请检查你输入的数据!","warning");
			return;
		}
		var data = $("#add-strategy-form").serialize();
		$.ajax({
			url:'${pageContext.request.contextPath}/admin/strategy/add',
			dataType:'json',
			type:'post',
			data:data,
			success:function(data){
				if(data.type == 'success'){
					$.messager.alert('信息提示','攻略添加成功！','info');
					$('#add-strategy-dialog').dialog('close');
					$('#strategy-dategrid').datagrid('reload');

				}else{
					$.messager.alert('信息提示',data.msg,'warning');
				}
			}
		});
	}
	
	/**
	*  添加记录
	*/
	function add(){
		var validate = $("#add-form").form("validate");
		if(!validate){
			$.messager.alert("消息提醒","请检查你输入的数据!","warning");
			return;
		}
		var data = $("#add-form").serialize();
		$.ajax({
			url:'add',
			dataType:'json',
			type:'post',
			data:data,
			success:function(data){
				if(data.type == 'success'){
					$.messager.alert('信息提示','添加成功！','info');
					$('#add-dialog').dialog('close');
					$('#data-datagrid').datagrid('reload');
					window.location.reload();
				}else{
					$.messager.alert('信息提示',data.msg,'warning');
				}
			}
		});
	}
	
	//攻略修改记录
	function editStrategy(){
		var validate = $("#edit-strategy-form").form("validate");
		if(!validate){
			$.messager.alert("消息提醒","请检查你输入的数据!","warning");
			return;
		}
		var data = $("#edit-strategy-form").serialize();
		$.ajax({
			url:'${pageContext.request.contextPath}/admin/strategy/edit',
			dataType:'json',
			type:'post',
			data:data,
			success:function(data){
				if(data.type == 'success'){
					$.messager.alert('信息提示','修改成功！','info');
					$('#edit-strategy-dialog').dialog('close');
					$('#strategy-dategrid').datagrid('reload');
				}else{
					$.messager.alert('信息提示',data.msg,'warning');
				}
			}
		});
	}
	
	//图片修改记录
	function editGalls(){
		var validate = $("#edit-gall-form").form("validate");
		if(!validate){
			$.messager.alert("消息提醒","请检查你输入的数据!","warning");
			return;
		}
		var data = $("#edit-gall-form").serialize();
		$.ajax({
			url:'${pageContext.request.contextPath}/admin/gall/edit',
			dataType:'json',
			type:'post',
			data:data,
			success:function(data){
				if(data.type == 'success'){
					$.messager.alert('信息提示','修改成功！','info');
					$('#edit-gall-dialog').dialog('close');
					$('#gall-dategrid').datagrid('reload');
				}else{
					$.messager.alert('信息提示',data.msg,'warning');
				}
			}
		});
	}
	/**
	* Name 修改记录
	*/
	function edit(){
		var validate = $("#edit-form").form("validate");
		if(!validate){
			$.messager.alert("消息提醒","请检查你输入的数据!","warning");
			return;
		}
		var data = $("#edit-form").serialize();
		$.ajax({
			url:'edit',
			dataType:'json',
			type:'post',
			data:data,
			success:function(data){
				if(data.type == 'success'){
					$.messager.alert('信息提示','修改成功！','info');
					$('#edit-dialog').dialog('close');
					$('#data-datagrid').datagrid('reload');
					window.location.reload();
				}else{
					$.messager.alert('信息提示',data.msg,'warning');
				}
			}
		});
	}
	
	/**
	* 删除记录
	*/
	function remove(){
		$.messager.confirm('信息提示','确定要删除该记录？', function(result){
			if(result){
				var item = $('#data-datagrid').datagrid('getSelections');
				if(item == null || item.length == 0){
					$.messager.alert('信息提示','请选择要删除的数据！','info');
					return;
				}
				var ids = '';
				for(var i=0;i<item.length;i++){
					ids += item[i].id + ',';
				}
				$.ajax({
					url:'delete',
					dataType:'json',
					type:'post',
					data:{ids:ids},
					success:function(data){
						if(data.type == 'success'){
							$.messager.alert('信息提示','删除成功！','info');
							$('#data-datagrid').datagrid('reload');
						}else{
							$.messager.alert('信息提示',data.msg,'warning');
						}
					}
				});
			}	
		});
	}
	
	/**
	* Name 打开添加窗口
	*/
	function openAdd(){
		//$('#add-form').form('clear');
		$('#add-dialog').dialog({
			closed: false,
			modal:true,
            title: "添加景点信息",
            buttons: [{
                text: '确定',
                iconCls: 'icon-ok',
                handler: add
            }, {
                text: '取消',
                iconCls: 'icon-cancel',
                handler: function () {
                    $('#add-dialog').dialog('close');                    
                }
            }],
            onBeforeOpen:function(){
            	//$("#add-form input").val('');
            }
        });
	}
	
	/**
	* 打开修改窗口
	*/
	function openEdit(){
		//$('#edit-form').form('clear');
		var item = $('#data-datagrid').datagrid('getSelections');
		if(item == null || item.length == 0){
			$.messager.alert('信息提示','请选择要修改的数据！','info');
			return;
		}
		if(item.length > 1){
			$.messager.alert('信息提示','请选择一条数据进行修改！','info');
			return;
		}
		item = item[0];
		$('#edit-dialog').dialog({
			closed: false,
			modal:true,
            title: "修改景点信息",
            buttons: [{
                text: '确定',
                iconCls: 'icon-ok',
                handler: edit
            }, {
                text: '取消',
                iconCls: 'icon-cancel',
                handler: function () {
                    $('#edit-dialog').dialog('close');                    
                }
            }],
            onBeforeOpen:function(){
            	$("#edit-id").val(item.id);
            	$("#edit-preview-photo").attr('src',item.photo);
				$("#edit-photo").val(item.photo);
            	$("#edit-title").val(item.title);
            	$("#edit-address").val(item.address);
            	$("#edit-type").val(item.type);
            	$("#edit-price").numberbox('setValue',item.price);
            	$("#edit-people").numberbox('setValue',item.people);
            	$("#edit-departTime").val(item.departTime);
            	$("#edit-days").numberbox('setValue',item.days);
            	$("#edit-noteAttention").val(item.noteAttention);
            	$("#edit-details").val(item.details);
            	ues.setContent(item.details);
            }
        });
	}	
	
	//添加攻略
	function addStrategy(pid){
		var id=pid;
		$("#add-sid").val(id);
		var option = {sid:id};
		$('#strategy-dategrid').datagrid('reload',option);
		$('#strategy-dialog').dialog({
		    title: '攻略列表',
		    width: 700,
		    height: 500,
		    closed: false,
		    cache: false,
		    modal: true
		});
	}
	
	//添加图片
	function addGall(pid){
		var id=pid;
		$("#add-g-sid").val(id);
		var option = {sid:id};
		$('#gall-dategrid').datagrid('reload',option);
		$('#gall-dialog').dialog({
		    title: '图片列表',
		    width: 700,
		    height: 500,
		    closed: false,
		    cache: false,
		    modal: true
		});
	}
	
	//添加图片操作
	function addGalls(){
		var validate = $("#add-gall-form").form("validate");
		if(!validate){
			$.messager.alert("消息提醒","请检查你输入的数据!","warning");
			return;
		}
		var data = $("#add-gall-form").serialize();
		$.ajax({
			url:'${pageContext.request.contextPath}/admin/gall/add',
			dataType:'json',
			type:'post',
			data:data,
			success:function(data){
				if(data.type == 'success'){
					$.messager.alert('信息提示','景点图片添加成功！','info');
					$('#add-gall-dialog').dialog('close');
					$('#gall-dategrid').datagrid('reload');

				}else{
					$.messager.alert('信息提示',data.msg,'warning');
				}
			}
		});
	}
	
	//攻略按钮组件
	var strategyToolbar = [{
		text:'添加',
		iconCls:'icon-add',
		handler:function(){
			$('#add-strategy-dialog').dialog({
				closed: false,
				modal:true,
	            title: "添加景点攻略",
	            buttons: [{
	                text: '确定',
	                iconCls: 'icon-ok',
	                handler: addStrategys
	            }, {
	                text: '取消',
	                iconCls: 'icon-cancel',
	                handler: function () {
	                    $('#add-strategy-dialog').dialog('close');                    
	                }
	            }]
	        });
			
			}
	},{
		text:'编辑',
		iconCls:'icon-pencil',
		handler:function(){
			var item = $('#strategy-dategrid').datagrid('getSelections');
			if(item == null || item.length == 0){
				$.messager.alert('信息提示','请选择要修改的数据！','info');
				return;
			}
			if(item.length > 1){
				$.messager.alert('信息提示','请选择一条数据进行修改！','info');
				return;
			}
			item = item[0];
			$('#edit-strategy-dialog').dialog({
				closed: false,
				modal:true,
	            title: "修改景点攻略信息",
	            buttons: [{
	                text: '确定',
	                iconCls: 'icon-ok',
	                handler: editStrategy
	            }, {
	                text: '取消',
	                iconCls: 'icon-cancel',
	                handler: function () {
	                    $('#edit-dialog').dialog('close');                    
	                }
	            }],
	            onBeforeOpen:function(){
	            	$("#edit-s-id").val(item.id);
	            	$("#edit-sid").val(item.sid);
	            	$("#edit-s-title").val(item.title);
	            	$("#edit-s-times").val(item.times);
	            	$("#edit-s-content").val(item.content);
	            	$("#edit-s-requireds").val(item.requireds);
	            }
	        });
			}
	},'-',{
		text:'删除',
		iconCls:'icon-remove',
		handler:function(){
			$.messager.confirm('信息提示','确定要删除该记录？', function(result){
				if(result){
					var item = $('#strategy-dategrid').datagrid('getSelections');
					if(item == null || item.length == 0){
						$.messager.alert('信息提示','请选择要删除的数据！','info');
						return;
					}
					var ids = '';
					for(var i=0;i<item.length;i++){
						ids += item[i].id + ',';
					}
					$.ajax({
						url:'${pageContext.request.contextPath}/admin/strategy/delete',
						dataType:'json',
						type:'post',
						data:{ids:ids},
						success:function(data){
							if(data.type == 'success'){
								$.messager.alert('信息提示','攻略删除成功！','info');
								$('#strategy-dategrid').datagrid('reload');
							}else{
								$.messager.alert('信息提示',data.msg,'warning');
							}
						}
					});
				}	
			});
			
		}
	}];
	
	//景点图片按钮组件
	var gallToolbar = [{
		text:'添加',
		iconCls:'icon-add',
		handler:function(){
			$('#add-gall-dialog').dialog({
				closed: false,
				modal:true,
	            title: "添加景点图片",
	            buttons: [{
	                text: '确定',
	                iconCls: 'icon-ok',
	                handler: addGalls
	            }, {
	                text: '取消',
	                iconCls: 'icon-cancel',
	                handler: function () {
	                    $('#add-gall-dialog').dialog('close');                    
	                }
	            }]
	        });
			
			}
	},{
		text:'编辑',
		iconCls:'icon-pencil',
		handler:function(){
			 var item = $('#gall-dategrid').datagrid('getSelections');
			if(item == null || item.length == 0){
				$.messager.alert('信息提示','请选择要修改的数据！','info');
				return;
			}
			if(item.length > 1){
				$.messager.alert('信息提示','请选择一条数据进行修改！','info');
				return;
			}
			item = item[0];
			$('#edit-gall-dialog').dialog({
				closed: false,
				modal:true,
	            title: "修改图片信息",
	            buttons: [{
	                text: '确定',
	                iconCls: 'icon-ok',
	                handler: editGalls
	            }, {
	                text: '取消',
	                iconCls: 'icon-cancel',
	                handler: function () {
	                    $('#edit-gall-dialog').dialog('close');                    
	                }
	            }],
	            onBeforeOpen:function(){
	            	$("#edit-g-id").val(item.id);
	            	$("#edit-g-sid").val(item.sid);
	            	$("#edit-g-title").val(item.title);
	            	$("#edit-gall-preview-photo").attr('src',item.photo);
	            	$("#edit-gall-photo").val(item.photo);
	            }
	        }); 
			}
	},'-',{
		text:'删除',
		iconCls:'icon-remove',
		handler:function(){
			 $.messager.confirm('信息提示','确定要删除该记录？', function(result){
				if(result){
					var item = $('#gall-dategrid').datagrid('getSelections');
					if(item == null || item.length == 0){
						$.messager.alert('信息提示','请选择要删除的数据！','info');
						return;
					}
					var ids = '';
					for(var i=0;i<item.length;i++){
						ids += item[i].id + ',';
					}
					$.ajax({
						url:'${pageContext.request.contextPath}/admin/gall/delete',
						dataType:'json',
						type:'post',
						data:{ids:ids},
						success:function(data){
							if(data.type == 'success'){
								$.messager.alert('信息提示','图片删除成功！','info');
								$('#gall-dategrid').datagrid('reload');
							}else{
								$.messager.alert('信息提示',data.msg,'warning');
							}
						}
					});
				}	
			}); 
			
		}
	}];
	//搜索按钮监听
	$("#search-btn").click(function(){
		var option = {title:$("#search-title").val()};
		$('#data-datagrid').datagrid('reload',option);
	});
	function add0(m){return m<10?'0'+m:m }
	function format(shijianchuo){
	//shijianchuo是整数，否则要parseInt转换
		var time = new Date(shijianchuo);
		var y = time.getFullYear();
		var m = time.getMonth()+1;
		var d = time.getDate();
		var h = time.getHours();
		var mm = time.getMinutes();
		var s = time.getSeconds();
		return y+'-'+add0(m)+'-'+add0(d)+' '+add0(h)+':'+add0(mm)+':'+add0(s);
	}
	/** 
	* 载入数据
	*/
	$('#data-datagrid').datagrid({
		url:'list',
		rownumbers:true,
		singleSelect:false,
		pageSize:20,           
		pagination:true,
		multiSort:true,
		fitColumns:true,
		idField:'id',
	    treeField:'name',
		fit:true,
		columns:[[
			{ field:'chk',checkbox:true},
			{ field:'photo',title:'封面图',width:200,align:'center',formatter:function(value,row,index){
				var img = '<img src="'+value+'" width="200px" />';
				return img;
			}},
			{ field:'title',title:'标题',width:100,sortable:true},
			{ field:'type',title:'类型',width:100},
			{ field:'price',title:'价格',width:100},
			{ field:'people',title:'人数',width:100},
			{ field:'departTime',title:'旅游时间',width:100},
			{ field:'address',title:'地址',width:200},
			{ field:'days',title:'天数',width:100},
			{ field:'createTime',title:'添加时间',width:200,formatter:function(value,row,index){
				return format(value);
			}},
			{ field:'icon',title:'操作',width:100,formatter:function(value,row,index){
				var test = '<a class="add-strategy" onclick="addStrategy('+row.id+')"></a><a class="add-gall" onclick="addGall('+row.id+')"></a>'
				return test;
			}},
		]],
		onLoadSuccess:function(data){  
			$('.add-strategy').linkbutton({text:'攻略',plain:true,iconCls:'icon-add'});  
			$('.add-gall').linkbutton({text:'图片',plain:true,iconCls:'icon-add'});  

		 }  
	});
</script>