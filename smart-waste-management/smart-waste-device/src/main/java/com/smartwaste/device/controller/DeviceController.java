package com.smartwaste.device.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.smartwaste.device.entity.Device;
import com.smartwaste.device.entity.Station;
import com.smartwaste.device.service.DeviceService;
import com.smartwaste.device.service.StationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 设备控制器
 */
@RestController
@RequestMapping("/device")
public class DeviceController {
    
    @Autowired
    private DeviceService deviceService;
    
    @Autowired
    private StationService stationService;
    
    /**
     * 获取所有设备列表
     */
    @GetMapping("/list")
    public List<Device> listAll() {
        LambdaQueryWrapper<Device> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Device::getDeleted, 0)
                   .orderByDesc(Device::getCreateTime);
        return deviceService.list(queryWrapper);
    }
    
    /**
     * 根据站点ID获取设备列表
     */
    @GetMapping("/list/station/{stationId}")
    public List<Device> listByStation(@PathVariable Long stationId) {
        return deviceService.getDevicesByStationId(stationId);
    }
    
    /**
     * 根据设备类型获取设备列表
     */
    @GetMapping("/list/type/{deviceType}")
    public List<Device> listByType(@PathVariable Integer deviceType) {
        return deviceService.getDevicesByType(deviceType);
    }
    
    /**
     * 分页查询设备列表
     */
    @GetMapping("/page")
    public IPage<Device> page(@RequestParam(defaultValue = "1") Integer current,
                              @RequestParam(defaultValue = "10") Integer size) {
        Page<Device> page = new Page<>(current, size);
        LambdaQueryWrapper<Device> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Device::getDeleted, 0)
                   .orderByDesc(Device::getCreateTime);
        return deviceService.page(page, queryWrapper);
    }
    
    /**
     * 根据ID获取设备详情
     */
    @GetMapping("/{id}")
    public Device getById(@PathVariable Long id) {
        return deviceService.getById(id);
    }
    
    /**
     * 新增设备
     */
    @PostMapping
    public Boolean save(@RequestBody Device device) {
        return deviceService.save(device);
    }
    
    /**
     * 修改设备
     */
    @PutMapping
    public Boolean update(@RequestBody Device device) {
        return deviceService.updateById(device);
    }
    
    /**
     * 更新设备状态
     */
    @PutMapping("/status/{id}")
    public Boolean updateStatus(@PathVariable Long id, @RequestParam Integer status) {
        return deviceService.updateDeviceStatus(id, status);
    }
    
    /**
     * 删除设备（逻辑删除）
     */
    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Long id) {
        return deviceService.removeById(id);
    }
    
    /**
     * 批量删除设备
     */
    @DeleteMapping("/batch")
    public Boolean deleteBatch(@RequestBody List<Long> ids) {
        return deviceService.removeByIds(ids);
    }
    
    /**
     * 获取站点地图数据（返回站点经纬度）
     */
    @GetMapping("/map/stations")
    public List<Map<String, Object>> getStationMapData() {
        List<Station> stations = stationService.getAllStations();
        return stations.stream()
                .map(station -> {
                    Map<String, Object> map = new java.util.HashMap<>();
                    map.put("id", station.getId());
                    map.put("name", station.getName());
                    map.put("address", station.getAddress());
                    map.put("longitude", station.getLongitude());
                    map.put("latitude", station.getLatitude());
                    map.put("status", station.getStatus());
                    return map;
                })
                .collect(Collectors.toList());
    }
    
    /**
     * 获取站点设备统计
     */
    @GetMapping("/stats/station/{stationId}")
    public Map<String, Object> getStationDeviceStats(@PathVariable Long stationId) {
        List<Device> devices = deviceService.getDevicesByStationId(stationId);
        
        long total = devices.size();
        long online = devices.stream().filter(d -> d.getStatus() == 1).count();
        long offline = devices.stream().filter(d -> d.getStatus() == 0).count();
        long fault = devices.stream().filter(d -> d.getStatus() == 2).count();
        
        Map<String, Object> stats = new java.util.HashMap<>();
        stats.put("stationId", stationId);
        stats.put("total", total);
        stats.put("online", online);
        stats.put("offline", offline);
        stats.put("fault", fault);
        return stats;
    }
}