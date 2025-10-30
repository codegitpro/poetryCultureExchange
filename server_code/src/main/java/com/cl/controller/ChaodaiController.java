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

import com.cl.entity.ChaodaiEntity;
import com.cl.entity.view.ChaodaiView;

import com.cl.service.ChaodaiService;
import com.cl.service.TokenService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;
import com.cl.utils.MapUtils;
import com.cl.utils.CommonUtil;

/**
 * 朝代
 * 后端接口
 * @author 
 * @email 
 * @date 2025-03-24 17:22:13
 */
@RestController
@RequestMapping("/chaodai")
public class ChaodaiController {
    @Autowired
    private ChaodaiService chaodaiService;









    /**
     * 后台列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,ChaodaiEntity chaodai,
                                            HttpServletRequest request){
                                    EntityWrapper<ChaodaiEntity> ew = new EntityWrapper<ChaodaiEntity>();
                                                        
        
        
        PageUtils page = chaodaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chaodai), params), params));
        return R.ok().put("data", page);
    }







    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,ChaodaiEntity chaodai,
		HttpServletRequest request){
        EntityWrapper<ChaodaiEntity> ew = new EntityWrapper<ChaodaiEntity>();

		PageUtils page = chaodaiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, chaodai), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( ChaodaiEntity chaodai){
       	EntityWrapper<ChaodaiEntity> ew = new EntityWrapper<ChaodaiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( chaodai, "chaodai")); 
        return R.ok().put("data", chaodaiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(ChaodaiEntity chaodai){
        EntityWrapper< ChaodaiEntity> ew = new EntityWrapper< ChaodaiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( chaodai, "chaodai")); 
		ChaodaiView chaodaiView =  chaodaiService.selectView(ew);
		return R.ok("查询朝代成功").put("data", chaodaiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        ChaodaiEntity chaodai = chaodaiService.selectById(id);
		chaodai = chaodaiService.selectView(new EntityWrapper<ChaodaiEntity>().eq("id", id));
        return R.ok().put("data", chaodai);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        ChaodaiEntity chaodai = chaodaiService.selectById(id);
		chaodai = chaodaiService.selectView(new EntityWrapper<ChaodaiEntity>().eq("id", id));
        return R.ok().put("data", chaodai);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    @SysLog("新增朝代")
    public R save(@RequestBody ChaodaiEntity chaodai, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chaodai);
        chaodaiService.insert(chaodai);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @SysLog("新增朝代")
    @RequestMapping("/add")
    public R add(@RequestBody ChaodaiEntity chaodai, HttpServletRequest request){
    	//ValidatorUtils.validateEntity(chaodai);
        chaodaiService.insert(chaodai);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    @SysLog("修改朝代")
    public R update(@RequestBody ChaodaiEntity chaodai, HttpServletRequest request){
        //ValidatorUtils.validateEntity(chaodai);
        chaodaiService.updateById(chaodai);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    @SysLog("删除朝代")
    public R delete(@RequestBody Long[] ids){
        chaodaiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	









}
