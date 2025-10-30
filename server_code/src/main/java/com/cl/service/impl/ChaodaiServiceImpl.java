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


import com.cl.dao.ChaodaiDao;
import com.cl.entity.ChaodaiEntity;
import com.cl.service.ChaodaiService;
import com.cl.entity.view.ChaodaiView;

@Service("chaodaiService")
public class ChaodaiServiceImpl extends ServiceImpl<ChaodaiDao, ChaodaiEntity> implements ChaodaiService {

    	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<ChaodaiEntity> page = this.selectPage(
                new Query<ChaodaiEntity>(params).getPage(),
                new EntityWrapper<ChaodaiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<ChaodaiEntity> wrapper) {
		  Page<ChaodaiView> page =new Query<ChaodaiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<ChaodaiView> selectListView(Wrapper<ChaodaiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public ChaodaiView selectView(Wrapper<ChaodaiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}
	
	


}
