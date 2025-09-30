package com.smartwaste.alert.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.smartwaste.alert.entity.RecycleOrder;
import org.apache.ibatis.annotations.Mapper;

/**
 * 回收订单Mapper接口
 */
@Mapper
public interface OrderMapper extends BaseMapper<RecycleOrder> {
    
}