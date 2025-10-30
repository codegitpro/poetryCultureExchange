package com.cl.dao;

import com.cl.entity.XuexichengguoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.XuexichengguoView;


/**
 * 学习成果
 * 
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
public interface XuexichengguoDao extends BaseMapper<XuexichengguoEntity> {
	
	List<XuexichengguoView> selectListView(@Param("ew") Wrapper<XuexichengguoEntity> wrapper);

	List<XuexichengguoView> selectListView(Pagination page,@Param("ew") Wrapper<XuexichengguoEntity> wrapper);
	
	XuexichengguoView selectView(@Param("ew") Wrapper<XuexichengguoEntity> wrapper);


}
