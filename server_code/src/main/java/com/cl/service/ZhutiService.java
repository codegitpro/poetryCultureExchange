package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ZhutiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ZhutiView;


/**
 * 主题
 *
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
public interface ZhutiService extends IService<ZhutiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ZhutiView> selectListView(Wrapper<ZhutiEntity> wrapper);
   	
   	ZhutiView selectView(@Param("ew") Wrapper<ZhutiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ZhutiEntity> wrapper);
   	
   
}

