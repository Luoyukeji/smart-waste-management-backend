package com.smartwaste.device.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.smartwaste.device.entity.Station;

import java.util.List;

/**
 * 站点服务接口
 */
public interface StationService extends IService<Station> {
    
    /**
     * 获取所有站点列表
     * @return 站点列表
     */
    List<Station> getAllStations();
    
    /**
     * 根据状态获取站点列表
     * @param status 站点状态
     * @return 站点列表
     */
    List<Station> getStationsByStatus(Integer status);
}