package com.cl.dao;

import com.cl.entity.ZhutiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhutiView;


/**
 * 主题
 * 
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
public interface ZhutiDao extends BaseMapper<ZhutiEntity> {
	
	List<ZhutiView> selectListView(@Param("ew") Wrapper<ZhutiEntity> wrapper);

	List<ZhutiView> selectListView(Pagination page,@Param("ew") Wrapper<ZhutiEntity> wrapper);
	
	ZhutiView selectView(@Param("ew") Wrapper<ZhutiEntity> wrapper);


}
