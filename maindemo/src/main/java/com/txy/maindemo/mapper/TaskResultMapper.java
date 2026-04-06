package com.txy.maindemo.mapper;

import com.txy.maindemo.domain.TaskResult;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Mapper
public interface TaskResultMapper {
    void upsert(@Param("taskResult") TaskResult taskResult);
}
