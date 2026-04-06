package com.txy.maindemo.mapper;

import com.txy.maindemo.domain.TaskInfo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Mapper
public interface TaskInfoMapper {
    Long insert(@Param("taskInfo") TaskInfo taskInfo);

    TaskInfo queryTaskInfoByTaskId(Long taskId);
}
