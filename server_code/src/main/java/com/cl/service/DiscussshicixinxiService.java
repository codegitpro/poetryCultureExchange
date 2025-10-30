package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.DiscussshicixinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.DiscussshicixinxiView;


/**
 * 诗词信息评论表
 *
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
public interface DiscussshicixinxiService extends IService<DiscussshicixinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<DiscussshicixinxiView> selectListView(Wrapper<DiscussshicixinxiEntity> wrapper);
   	
   	DiscussshicixinxiView selectView(@Param("ew") Wrapper<DiscussshicixinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<DiscussshicixinxiEntity> wrapper);
   	
   
}

