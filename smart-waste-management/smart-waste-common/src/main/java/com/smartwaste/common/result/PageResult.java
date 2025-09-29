package com.smartwaste.common.result;

import lombok.Data;
import java.util.List;

/**
 * 分页响应结果类
 *
 * @param <T> 数据类型
 */
@Data
public class PageResult<T> {
    
    /**
     * 数据列表
     */
    private List<T> records;
    
    /**
     * 总记录数
     */
    private Long total;
    
    /**
     * 当前页码
     */
    private Long current;
    
    /**
     * 每页大小
     */
    private Long size;
    
    public PageResult() {
    }
    
    public PageResult(List<T> records, Long total, Long current, Long size) {
        this.records = records;
        this.total = total;
        this.current = current;
        this.size = size;
    }
    
    /**
     * 创建分页响应
     */
    public static <T> PageResult<T> of(List<T> records, Long total, Long current, Long size) {
        return new PageResult<>(records, total, current, size);
    }
    
    /**
     * 获取总页数
     */
    public Long getPages() {
        if (size == null || size == 0) {
            return 0L;
        }
        return (total + size - 1) / size;
    }
    
    /**
     * 判断是否有上一页
     */
    public boolean hasPrevious() {
        return current != null && current > 1;
    }
    
    /**
     * 判断是否有下一页
     */
    public boolean hasNext() {
        return current != null && getPages() != null && current < getPages();
    }
}