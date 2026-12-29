package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.Tourist;

/**
 * 游客类dao
 * @author llq
 *
 */
@Repository
public interface TouristDao {
	public Tourist findByName(String name); //根据name查询用户
	public int add(Tourist tourist);//添加游客信息
	public int edit(Tourist tourist);//编辑游客信息
	public int editPassword(Tourist tourist);//修改游客密码
	public int delete(String ids);//批量删除游客信息
	public List<Tourist> findList(Map<String, Object> queryMap);//分页查询游客信息
	public int getTotal(Map<String, Object> queryMap);//查询游客的信息总量
	public Tourist findByPhone(@Param("phone")String phone);

}
