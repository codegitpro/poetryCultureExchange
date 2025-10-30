package com.cl.dao;

import com.cl.entity.DiscussshicixinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussshicixinxiView;


/**
 * 诗词信息评论表
 * 
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
public interface DiscussshicixinxiDao extends BaseMapper<DiscussshicixinxiEntity> {
	
	List<DiscussshicixinxiView> selectListView(@Param("ew") Wrapper<DiscussshicixinxiEntity> wrapper);

	List<DiscussshicixinxiView> selectListView(Pagination page,@Param("ew") Wrapper<DiscussshicixinxiEntity> wrapper);
	
	DiscussshicixinxiView selectView(@Param("ew") Wrapper<DiscussshicixinxiEntity> wrapper);


}
