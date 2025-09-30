package com.smartwaste.device.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smartwaste.device.entity.Station;
import org.apache.ibatis.annotations.Mapper;

/**
 * 站点Mapper接口
 */
@Mapper
public interface StationMapper extends BaseMapper<Station> {
    
}