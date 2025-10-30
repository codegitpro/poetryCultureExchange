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


import com.cl.dao.DiscussshicixinxiDao;
import com.cl.entity.DiscussshicixinxiEntity;
import com.cl.service.DiscussshicixinxiService;
import com.cl.entity.view.DiscussshicixinxiView;

@Service("discussshicixinxiService")
public class DiscussshicixinxiServiceImpl extends ServiceImpl<DiscussshicixinxiDao, DiscussshicixinxiEntity> implements DiscussshicixinxiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<DiscussshicixinxiEntity> page = this.selectPage(
                new Query<DiscussshicixinxiEntity>(params).getPage(),
                new EntityWrapper<DiscussshicixinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<DiscussshicixinxiEntity> wrapper) {
		  Page<DiscussshicixinxiView> page =new Query<DiscussshicixinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<DiscussshicixinxiView> selectListView(Wrapper<DiscussshicixinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public DiscussshicixinxiView selectView(Wrapper<DiscussshicixinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
