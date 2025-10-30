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


import com.cl.dao.ZhutiDao;
import com.cl.entity.ZhutiEntity;
import com.cl.service.ZhutiService;
import com.cl.entity.view.ZhutiView;

@Service("zhutiService")
public class ZhutiServiceImpl extends ServiceImpl<ZhutiDao, ZhutiEntity> implements ZhutiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ZhutiEntity> page = this.selectPage(
                new Query<ZhutiEntity>(params).getPage(),
                new EntityWrapper<ZhutiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ZhutiEntity> wrapper) {
		  Page<ZhutiView> page =new Query<ZhutiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ZhutiView> selectListView(Wrapper<ZhutiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ZhutiView selectView(Wrapper<ZhutiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
