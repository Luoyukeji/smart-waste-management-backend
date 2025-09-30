package com.smartwaste.device.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.smartwaste.device.entity.Device;
import com.smartwaste.device.mapper.DeviceMapper;
import com.smartwaste.device.service.DeviceService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 设备服务实现类
 */
@Service
public class DeviceServiceImpl extends ServiceImpl<DeviceMapper, Device> implements DeviceService {
    
    @Override
    public List<Device> getDevicesByStationId(Long stationId) {
        LambdaQueryWrapper<Device> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Device::getDeleted, 0)
                   .eq(Device::getStationId, stationId)
                   .orderByDesc(Device::getCreateTime);
        return this.list(queryWrapper);
    }
    
    @Override
    public List<Device> getDevicesByType(Integer deviceType) {
        LambdaQueryWrapper<Device> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Device::getDeleted, 0)
                   .eq(Device::getDeviceType, deviceType)
                   .orderByDesc(Device::getCreateTime);
        return this.list(queryWrapper);
    }
    
    @Override
    public Boolean updateDeviceStatus(Long deviceId, Integer status) {
        LambdaUpdateWrapper<Device> updateWrapper = new LambdaUpdateWrapper<>();
        updateWrapper.eq(Device::getId, deviceId)
                    .eq(Device::getDeleted, 0)
                    .set(Device::getStatus, status);
        return this.update(updateWrapper);
    }
}