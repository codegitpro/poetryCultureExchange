package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ChaodaiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ChaodaiView;


/**
 * 朝代
 *
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
public interface ChaodaiService extends IService<ChaodaiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ChaodaiView> selectListView(Wrapper<ChaodaiEntity> wrapper);
   	
   	ChaodaiView selectView(@Param("ew") Wrapper<ChaodaiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ChaodaiEntity> wrapper);
   	
   
}

