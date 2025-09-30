package com.smartwaste.device.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.smartwaste.device.entity.Device;

import java.util.List;

/**
 * 设备服务接口
 */
public interface DeviceService extends IService<Device> {
    
    /**
     * 根据站点ID获取设备列表
     * @param stationId 站点ID
     * @return 设备列表
     */
    List<Device> getDevicesByStationId(Long stationId);
    
    /**
     * 根据设备类型获取设备列表
     * @param deviceType 设备类型
     * @return 设备列表
     */
    List<Device> getDevicesByType(Integer deviceType);
    
    /**
     * 更新设备状态
     * @param deviceId 设备ID
     * @param status 设备状态
     * @return 是否成功
     */
    Boolean updateDeviceStatus(Long deviceId, Integer status);
}