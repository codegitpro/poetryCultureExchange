package com.cl.controller;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

import com.cl.utils.ValidatorUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.annotation.SysLog;

import com.cl.entity.ZhutiEntity;
import com.cl.entity.view.ZhutiView;

import com.cl.service.ZhutiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 主题
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
@RestController
@RequestMapping("/zhuti")
public class ZhutiController {
    @Autowired
    private ZhutiService zhutiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ZhutiEntity zhuti,
                                            HttpServletRequest request){
                                    EntityWrapper<ZhutiEntity> ew = new EntityWrapper<ZhutiEntity>();
                                                        
        
        
        PageUtils page = zhutiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuti), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ZhutiEntity zhuti,
		HttpServletRequest request){
        EntityWrapper<ZhutiEntity> ew = new EntityWrapper<ZhutiEntity>();

		PageUtils page = zhutiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, zhuti), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ZhutiEntity zhuti){
       	EntityWrapper<ZhutiEntity> ew = new EntityWrapper<ZhutiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( zhuti, "zhuti")); 
        return R.ok().put("data", zhutiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ZhutiEntity zhuti){
        EntityWrapper< ZhutiEntity> ew = new EntityWrapper< ZhutiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( zhuti, "zhuti")); 
		ZhutiView zhutiView =  zhutiService.selectView(ew);
		return R.ok("查询主题成功").put("data", zhutiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ZhutiEntity zhuti = zhutiService.selectById(id);
		zhuti = zhutiService.selectView(new EntityWrapper<ZhutiEntity>().eq("id", id));
        return R.ok().put("data", zhuti);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ZhutiEntity zhuti = zhutiService.selectById(id);
		zhuti = zhutiService.selectView(new EntityWrapper<ZhutiEntity>().eq("id", id));
        return R.ok().put("data", zhuti);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增主题")
    public R save(@RequestBody ZhutiEntity zhuti, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(zhuti);
        zhutiService.insert(zhuti);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增主题")
    @RequestMapping("/add")
    public R add(@RequestBody ZhutiEntity zhuti, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(zhuti);
        zhutiService.insert(zhuti);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改主题")
    public R update(@RequestBody ZhutiEntity zhuti, HttpServletRequest request){
        //ValidatorUtils.validateEntity(zhuti);
        zhutiService.updateById(zhuti);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除主题")
    public R delete(@RequestBody Long[] ids){
        zhutiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
