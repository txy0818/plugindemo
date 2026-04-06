package com.txy.maindemo.mapper;

import com.txy.maindemo.domain.Task;
import com.txy.maindemo.domain.TaskPhase;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Mapper
public interface TaskMapper {
    void insert(@Param("task") Task task);
    void upsert(@Param("task") Task task);

    Task queryTaskById(@Param("taskId")Long taskId);

    void updateTaskById(@Param("taskId") Long taskId, @Param("operator") String operator, @Param("updateTime") Long updateTime, @Param("phase") Integer phase);
}
