package com.smartwaste.device.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.smartwaste.device.entity.Station;
import com.smartwaste.device.mapper.StationMapper;
import com.smartwaste.device.service.StationService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 站点服务实现类
 */
@Service
public class StationServiceImpl extends ServiceImpl<StationMapper, Station> implements StationService {
    
    @Override
    public List<Station> getAllStations() {
        LambdaQueryWrapper<Station> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Station::getDeleted, 0)
                   .orderByDesc(Station::getCreateTime);
        return this.list(queryWrapper);
    }
    
    @Override
    public List<Station> getStationsByStatus(Integer status) {
        LambdaQueryWrapper<Station> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Station::getDeleted, 0)
                   .eq(Station::getStatus, status)
                   .orderByDesc(Station::getCreateTime);
        return this.list(queryWrapper);
    }
}