package com.cl.dao;

import com.cl.entity.ChaodaiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChaodaiView;


/**
 * 朝代
 * 
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
public interface ChaodaiDao extends BaseMapper<ChaodaiEntity> {
	
	List<ChaodaiView> selectListView(@Param("ew") Wrapper<ChaodaiEntity> wrapper);

	List<ChaodaiView> selectListView(Pagination page,@Param("ew") Wrapper<ChaodaiEntity> wrapper);
	
	ChaodaiView selectView(@Param("ew") Wrapper<ChaodaiEntity> wrapper);


}
