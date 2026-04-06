CREATE DATABASE IF NOT EXISTS model_annotation
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

use model_annotation;

CREATE TABLE model_annotation.task (
       id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '任务ID',

       batch_id BIGINT NOT NULL COMMENT '批次号',

       plugin_name VARCHAR(64) NOT NULL COMMENT '插件名称(如 spu_match_plugin)',

       task_type VARCHAR(32) NOT NULL COMMENT '任务类型 spu/sku/brand',

       phase INT NOT NULL COMMENT '阶段 10,20,30',

       operator VARCHAR(64) DEFAULT NULL COMMENT '处理人',

       ext JSON DEFAULT NULL COMMENT '扩展字段(JSON)',

       create_time BIGINT NOT NULL COMMENT '创建时间',

       update_time BIGINT NOT NULL COMMENT '更新时间',

       INDEX idx_batch (batch_id),
       INDEX idx_operator (operator),
       INDEX idx_phase (phase)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标注任务元数据表';

CREATE TABLE model_annotation.task_result (
      id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',

      task_id BIGINT NOT NULL COMMENT '任务ID',

      action_code VARCHAR(32) NOT NULL COMMENT '操作类型 MATCH/UNMATCH/UNCERTAIN/REJECT',

      payload JSON NOT NULL COMMENT '操作数据(JSON结构) {"selectedRightIds": ["sku_888", "sku_999"]}',

      result_time BIGINT NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间',

      UNIQUE KEY uk_task_result (task_id, action_code),
      INDEX idx_task (task_id),
      INDEX idx_action (action_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标注结果表';


CREATE TABLE model_annotation.task_info (
       id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT 'ID',
       task_id BIGINT COMMENT '任务ID',

       data JSON DEFAULT NULL COMMENT '打标数据',

       INDEX idx_task (task_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='模拟hbase';