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

import com.cl.entity.XuexichengguoEntity;
import com.cl.entity.view.XuexichengguoView;

import com.cl.service.XuexichengguoService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 学习成果
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
@RestController
@RequestMapping("/xuexichengguo")
public class XuexichengguoController {
    @Autowired
    private XuexichengguoService xuexichengguoService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,XuexichengguoEntity xuexichengguo,
                                                                                                                                                        HttpServletRequest request){
                    String tableName = request.getSession().getAttribute("tableName").toString();
                                                                                                                                                                                        if(tableName.equals("yonghu")) {
                    xuexichengguo.setYonghu((String)request.getSession().getAttribute("username"));
                                    }
                                                                                                                                                                                EntityWrapper<XuexichengguoEntity> ew = new EntityWrapper<XuexichengguoEntity>();
                                                                                                                                                                                                                                            
        
        
        PageUtils page = xuexichengguoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuexichengguo), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,XuexichengguoEntity xuexichengguo,
		HttpServletRequest request){
        EntityWrapper<XuexichengguoEntity> ew = new EntityWrapper<XuexichengguoEntity>();

		PageUtils page = xuexichengguoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, xuexichengguo), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( XuexichengguoEntity xuexichengguo){
       	EntityWrapper<XuexichengguoEntity> ew = new EntityWrapper<XuexichengguoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( xuexichengguo, "xuexichengguo")); 
        return R.ok().put("data", xuexichengguoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(XuexichengguoEntity xuexichengguo){
        EntityWrapper< XuexichengguoEntity> ew = new EntityWrapper< XuexichengguoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( xuexichengguo, "xuexichengguo")); 
		XuexichengguoView xuexichengguoView =  xuexichengguoService.selectView(ew);
		return R.ok("查询学习成果成功").put("data", xuexichengguoView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        XuexichengguoEntity xuexichengguo = xuexichengguoService.selectById(id);
		xuexichengguo = xuexichengguoService.selectView(new EntityWrapper<XuexichengguoEntity>().eq("id", id));
        return R.ok().put("data", xuexichengguo);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        XuexichengguoEntity xuexichengguo = xuexichengguoService.selectById(id);
		xuexichengguo = xuexichengguoService.selectView(new EntityWrapper<XuexichengguoEntity>().eq("id", id));
        return R.ok().put("data", xuexichengguo);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增学习成果")
    public R save(@RequestBody XuexichengguoEntity xuexichengguo, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xuexichengguo);
        xuexichengguoService.insert(xuexichengguo);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增学习成果")
    @RequestMapping("/add")
    public R add(@RequestBody XuexichengguoEntity xuexichengguo, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(xuexichengguo);
        xuexichengguoService.insert(xuexichengguo);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改学习成果")
    public R update(@RequestBody XuexichengguoEntity xuexichengguo, HttpServletRequest request){
        //ValidatorUtils.validateEntity(xuexichengguo);
        xuexichengguoService.updateById(xuexichengguo);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除学习成果")
    public R delete(@RequestBody Long[] ids){
        xuexichengguoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
