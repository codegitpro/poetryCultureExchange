package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ShicixinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShicixinxiView;


/**
 * 诗词信息
 *
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
public interface ShicixinxiService extends IService<ShicixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShicixinxiView> selectListView(Wrapper<ShicixinxiEntity> wrapper);
   	
   	ShicixinxiView selectView(@Param("ew") Wrapper<ShicixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShicixinxiEntity> wrapper);
   	
   
    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<ShicixinxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<ShicixinxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<ShicixinxiEntity> wrapper);



}

