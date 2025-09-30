package com.smartwaste.device.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.smartwaste.device.entity.Station;
import com.smartwaste.device.service.StationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 站点控制器
 */
@RestController
@RequestMapping("/station")
public class StationController {
    
    @Autowired
    private StationService stationService;
    
    /**
     * 获取所有站点列表
     */
    @GetMapping("/list")
    public List<Station> listAll() {
        return stationService.getAllStations();
    }
    
    /**
     * 根据状态获取站点列表
     */
    @GetMapping("/list/status/{status}")
    public List<Station> listByStatus(@PathVariable Integer status) {
        return stationService.getStationsByStatus(status);
    }
    
    /**
     * 分页查询站点列表
     */
    @GetMapping("/page")
    public IPage<Station> page(@RequestParam(defaultValue = "1") Integer current,
                               @RequestParam(defaultValue = "10") Integer size) {
        Page<Station> page = new Page<>(current, size);
        LambdaQueryWrapper<Station> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Station::getDeleted, 0)
                   .orderByDesc(Station::getCreateTime);
        return stationService.page(page, queryWrapper);
    }
    
    /**
     * 根据ID获取站点详情
     */
    @GetMapping("/{id}")
    public Station getById(@PathVariable Long id) {
        return stationService.getById(id);
    }
    
    /**
     * 新增站点
     */
    @PostMapping
    public Boolean save(@RequestBody Station station) {
        return stationService.save(station);
    }
    
    /**
     * 修改站点
     */
    @PutMapping
    public Boolean update(@RequestBody Station station) {
        return stationService.updateById(station);
    }
    
    /**
     * 删除站点（逻辑删除）
     */
    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Long id) {
        return stationService.removeById(id);
    }
    
    /**
     * 批量删除站点
     */
    @DeleteMapping("/batch")
    public Boolean deleteBatch(@RequestBody List<Long> ids) {
        return stationService.removeByIds(ids);
    }
}