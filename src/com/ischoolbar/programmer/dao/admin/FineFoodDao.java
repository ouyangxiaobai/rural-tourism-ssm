package com.ischoolbar.programmer.dao.admin;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ischoolbar.programmer.entity.admin.FineFood;

/**
 * 美食dao
 * @author llq
 *
 */
@Repository
public interface FineFoodDao {
	public FineFood findByName(String name); //根据标题查询美食
	public FineFood findById(@Param("id")Long id);//根据id查询美食
	public int add(FineFood fineFood);//添加美食
	public int edit(FineFood fineFood);//编辑美食
	public int delete(String ids);//删除美食
	public List<FineFood> findList(Map<String, Object> queryMap);//分页查询美食
	public int getTotal(Map<String, Object> queryMap);//查询美食总条数
	public List<FineFood> findTop5ByCreateTime();//根据创建时间查询美食

}
