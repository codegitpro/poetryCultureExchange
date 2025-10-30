package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.XuexichengguoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.XuexichengguoView;


/**
 * 学习成果
 *
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
public interface XuexichengguoService extends IService<XuexichengguoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<XuexichengguoView> selectListView(Wrapper<XuexichengguoEntity> wrapper);
   	
   	XuexichengguoView selectView(@Param("ew") Wrapper<XuexichengguoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<XuexichengguoEntity> wrapper);
   	
   
}

