package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.ShicixinxiDao;
import com.cl.entity.ShicixinxiEntity;
import com.cl.service.ShicixinxiService;
import com.cl.entity.view.ShicixinxiView;

@Service("shicixinxiService")
public class ShicixinxiServiceImpl extends ServiceImpl<ShicixinxiDao, ShicixinxiEntity> implements ShicixinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ShicixinxiEntity> page = this.selectPage(
                new Query<ShicixinxiEntity>(params).getPage(),
                new EntityWrapper<ShicixinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ShicixinxiEntity> wrapper) {
		  Page<ShicixinxiView> page =new Query<ShicixinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ShicixinxiView> selectListView(Wrapper<ShicixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ShicixinxiView selectView(Wrapper<ShicixinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<ShicixinxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<ShicixinxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<ShicixinxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
