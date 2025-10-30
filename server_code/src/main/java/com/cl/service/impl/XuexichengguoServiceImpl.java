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


import com.cl.dao.XuexichengguoDao;
import com.cl.entity.XuexichengguoEntity;
import com.cl.service.XuexichengguoService;
import com.cl.entity.view.XuexichengguoView;

@Service("xuexichengguoService")
public class XuexichengguoServiceImpl extends ServiceImpl<XuexichengguoDao, XuexichengguoEntity> implements XuexichengguoService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XuexichengguoEntity> page = this.selectPage(
                new Query<XuexichengguoEntity>(params).getPage(),
                new EntityWrapper<XuexichengguoEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<XuexichengguoEntity> wrapper) {
		  Page<XuexichengguoView> page =new Query<XuexichengguoView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<XuexichengguoView> selectListView(Wrapper<XuexichengguoEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XuexichengguoView selectView(Wrapper<XuexichengguoEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
