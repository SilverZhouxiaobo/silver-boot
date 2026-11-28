-- =============================================================
-- Silver-Boot 基础项目初始化脚本 (MySQL 5.7+ / 8.0, UTF-8)
-- 包含：系统管理、系统监控、异步任务调度、流程管理元数据
-- Flowable 的 ACT_* 表由引擎根据 application.yml 自动创建
-- =============================================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- 1. 系统管理：用户
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL COMMENT '用户编码',
  `name` varchar(200) DEFAULT NULL COMMENT '用户名称',
  `status` varchar(20) DEFAULT NULL COMMENT '状态',
  `sort` int(11) DEFAULT NULL COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_dept` varchar(64) DEFAULT NULL COMMENT '创建部门',
  `create_by` varchar(64) DEFAULT NULL COMMENT '创建人',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_by` varchar(64) DEFAULT NULL COMMENT '更新人',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `del_flag` tinyint(1) DEFAULT '0' COMMENT '删除标志',
  `type` varchar(20) DEFAULT NULL COMMENT '用户类型',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
  `mobile` varchar(20) DEFAULT NULL COMMENT '手机号',
  `birthday` datetime DEFAULT NULL COMMENT '生日',
  `sex` varchar(10) DEFAULT NULL COMMENT '性别',
  `avatar` varchar(500) DEFAULT NULL COMMENT '头像',
  `password` varchar(200) DEFAULT NULL COMMENT '密码',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_sys_user_code` (`code`),
  KEY `idx_sys_user_mobile` (`mobile`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户信息表';

-- ----------------------------
-- 2. 系统管理：角色/菜单/部门/岗位及关联表
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL COMMENT '角色编码',
  `name` varchar(200) DEFAULT NULL COMMENT '角色名称',
  `status` varchar(20) DEFAULT NULL COMMENT '状态',
  `sort` int(11) DEFAULT NULL COMMENT '排序',
  `remark` varchar(500) DEFAULT NULL COMMENT '备注',
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `type` varchar(20) DEFAULT NULL COMMENT '角色类型',
  `scope` varchar(20) DEFAULT NULL COMMENT '数据范围',
  `bus_id` varchar(64) DEFAULT NULL COMMENT '业务ID',
  `built` tinyint(1) DEFAULT '0' COMMENT '是否内置',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色信息表';

DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL COMMENT '菜单编码',
  `name` varchar(200) DEFAULT NULL COMMENT '菜单名称',
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `pid` varchar(64) DEFAULT NULL COMMENT '父节点',
  `node` varchar(500) DEFAULT NULL COMMENT '节点路径',
  `type` varchar(20) DEFAULT NULL COMMENT '菜单类型',
  `icon` varchar(200) DEFAULT NULL COMMENT '图标',
  `url` varchar(500) DEFAULT NULL COMMENT '请求地址',
  `param` varchar(500) DEFAULT NULL COMMENT '参数',
  `component` varchar(500) DEFAULT NULL COMMENT '组件路径',
  `path` varchar(500) DEFAULT NULL COMMENT '路由地址',
  `visible` tinyint(1) DEFAULT '1' COMMENT '是否显示',
  `frame` tinyint(1) DEFAULT '0' COMMENT '是否内嵌',
  `cache` tinyint(1) DEFAULT '0' COMMENT '是否缓存',
  PRIMARY KEY (`id`),
  KEY `idx_sys_menu_pid` (`pid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜单信息表';

DROP TABLE IF EXISTS `sys_dept`;
CREATE TABLE `sys_dept` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `pid` varchar(64) DEFAULT NULL,
  `node` varchar(500) DEFAULT NULL,
  `tenant_id` varchar(64) DEFAULT NULL COMMENT '租户ID',
  `type` varchar(20) DEFAULT NULL COMMENT '部门类型',
  PRIMARY KEY (`id`),
  KEY `idx_sys_dept_pid` (`pid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='部门信息表';

DROP TABLE IF EXISTS `sys_post`;
CREATE TABLE `sys_post` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `type` varchar(20) DEFAULT NULL COMMENT '岗位类型',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='岗位信息表';

DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `user_id` varchar(64) NOT NULL COMMENT '用户ID',
  `role_id` varchar(64) NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`),
  KEY `idx_sys_user_role_user` (`user_id`),
  KEY `idx_sys_user_role_role` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色关联表';

DROP TABLE IF EXISTS `sys_user_post`;
CREATE TABLE `sys_user_post` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `dept_post_id` varchar(64) DEFAULT NULL,
  `dept_id` varchar(64) DEFAULT NULL,
  `post_id` varchar(64) DEFAULT NULL,
  `user_id` varchar(64) DEFAULT NULL,
  `type` varchar(20) DEFAULT NULL,
  `start_time` datetime DEFAULT NULL,
  `stop_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_sys_user_post_user` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户岗位关联表';

DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `role_id` varchar(64) NOT NULL COMMENT '角色ID',
  `menu_id` varchar(64) NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`id`),
  KEY `idx_sys_role_menu_role` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色菜单关联表';

DROP TABLE IF EXISTS `sys_role_dept`;
CREATE TABLE `sys_role_dept` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `role_id` varchar(64) NOT NULL COMMENT '角色ID',
  `dept_id` varchar(64) NOT NULL COMMENT '部门ID',
  PRIMARY KEY (`id`),
  KEY `idx_sys_role_dept_role` (`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色部门关联表';

DROP TABLE IF EXISTS `sys_dept_user`;
CREATE TABLE `sys_dept_user` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `dept_id` varchar(64) DEFAULT NULL,
  `user_id` varchar(64) DEFAULT NULL,
  `user_type` varchar(20) DEFAULT NULL,
  `start_time` datetime DEFAULT NULL,
  `stop_time` datetime DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_sys_dept_user_dept` (`dept_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='部门用户关联表';

DROP TABLE IF EXISTS `sys_dept_post`;
CREATE TABLE `sys_dept_post` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `dept_id` varchar(64) DEFAULT NULL,
  `post_id` varchar(64) DEFAULT NULL,
  `post_code` varchar(100) DEFAULT NULL,
  `post_name` varchar(200) DEFAULT NULL,
  `post_type` varchar(20) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `post_num` int(11) DEFAULT NULL,
  `partable` tinyint(1) DEFAULT '0',
  `remark` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='部门岗位关联表';

-- ----------------------------
-- 3. 系统管理：租户、字典、参数、客户端等
-- ----------------------------
DROP TABLE IF EXISTS `sys_tenant`;
CREATE TABLE `sys_tenant` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `domain` varchar(500) DEFAULT NULL,
  `group_id` varchar(64) DEFAULT NULL,
  `start_time` datetime DEFAULT NULL,
  `stop_time` datetime DEFAULT NULL,
  `capacity` bigint(20) DEFAULT NULL,
  `phone` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='租户信息表';

DROP TABLE IF EXISTS `sys_tenant_group`;
CREATE TABLE `sys_tenant_group` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='租户套餐表';

DROP TABLE IF EXISTS `sys_tenant_user`;
CREATE TABLE `sys_tenant_user` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `tenant_id` varchar(64) DEFAULT NULL,
  `dept_id` varchar(64) DEFAULT NULL,
  `post_id` varchar(64) DEFAULT NULL,
  `user_id` varchar(64) DEFAULT NULL,
  `user_type` varchar(20) DEFAULT NULL,
  `start_time` datetime DEFAULT NULL,
  `stop_time` datetime DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='租户用户关联表';

DROP TABLE IF EXISTS `sys_tenant_menu`;
CREATE TABLE `sys_tenant_menu` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `tenant_id` varchar(64) DEFAULT NULL,
  `menu_id` varchar(64) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='租户菜单关联表';

DROP TABLE IF EXISTS `sys_dict`;
CREATE TABLE `sys_dict` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='字典类型表';

DROP TABLE IF EXISTS `sys_dict_data`;
CREATE TABLE `sys_dict_data` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `type` varchar(100) DEFAULT NULL COMMENT '字典类型',
  `defaulted` tinyint(1) DEFAULT '0',
  `css_class` varchar(100) DEFAULT NULL,
  `list_class` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_sys_dict_data_type` (`type`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='字典数据表';

DROP TABLE IF EXISTS `sys_param`;
CREATE TABLE `sys_param` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `value` varchar(2000) DEFAULT NULL COMMENT '参数值',
  `built` tinyint(1) DEFAULT '0' COMMENT '是否内置',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_sys_param_code` (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='参数配置表';

DROP TABLE IF EXISTS `sys_serial`;
CREATE TABLE `sys_serial` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `bus_code` varchar(100) DEFAULT NULL COMMENT '业务编码',
  `prefix` varchar(100) DEFAULT NULL COMMENT '前缀',
  `format` varchar(100) DEFAULT NULL COMMENT '生成周期',
  `expression` varchar(500) DEFAULT NULL COMMENT '数据域表达式',
  `template` varchar(100) DEFAULT NULL COMMENT '序列号模板',
  `last_num` int(11) DEFAULT '0' COMMENT '最新序号',
  `last_time` datetime DEFAULT NULL COMMENT '最新生成时间',
  `enable` tinyint(1) DEFAULT '1' COMMENT '是否启用',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_sys_serial_bus_code` (`bus_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='序列号配置表';

DROP TABLE IF EXISTS `sys_client`;
CREATE TABLE `sys_client` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `register` tinyint(1) DEFAULT '0',
  `captcha` varchar(20) DEFAULT NULL,
  `web_url` varchar(500) DEFAULT NULL,
  `grant_type` varchar(100) DEFAULT NULL,
  `device_type` varchar(20) DEFAULT NULL,
  `active_timeout` bigint(20) DEFAULT NULL,
  `timeout` bigint(20) DEFAULT NULL,
  `secret` varchar(500) DEFAULT NULL,
  `public_key` varchar(2000) DEFAULT NULL,
  `private_key` varchar(2000) DEFAULT NULL,
  `signatrue` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='客户端管理表';

DROP TABLE IF EXISTS `sys_website`;
CREATE TABLE `sys_website` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `user_id` varchar(64) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `link` varchar(500) DEFAULT NULL,
  `img` varchar(500) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='网站导航表';

DROP TABLE IF EXISTS `sys_social`;
CREATE TABLE `sys_social` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `tenant_id` varchar(64) DEFAULT NULL,
  `user_id` varchar(64) DEFAULT NULL,
  `auth_id` varchar(100) DEFAULT NULL,
  `source` varchar(50) DEFAULT NULL,
  `access_token` varchar(1000) DEFAULT NULL,
  `expire_in` int(11) DEFAULT NULL,
  `refresh_token` varchar(1000) DEFAULT NULL,
  `open_id` varchar(200) DEFAULT NULL,
  `user_name` varchar(200) DEFAULT NULL,
  `nick_name` varchar(200) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `avatar` varchar(500) DEFAULT NULL,
  `access_code` varchar(200) DEFAULT NULL,
  `union_id` varchar(200) DEFAULT NULL,
  `scope` varchar(500) DEFAULT NULL,
  `token_type` varchar(50) DEFAULT NULL,
  `id_token` varchar(1000) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='第三方登录绑定表';

DROP TABLE IF EXISTS `sys_user_mail`;
CREATE TABLE `sys_user_mail` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `user_id` varchar(64) DEFAULT NULL,
  `mail_addr` varchar(200) DEFAULT NULL,
  `smtp_addr` varchar(200) DEFAULT NULL,
  `smtp_user` varchar(200) DEFAULT NULL,
  `smtp_pass` varchar(500) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户邮箱配置表';

DROP TABLE IF EXISTS `sys_user_avatar`;
CREATE TABLE `sys_user_avatar` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `user_id` varchar(64) DEFAULT NULL,
  `file_name` varchar(200) DEFAULT NULL,
  `file_path` varchar(500) DEFAULT NULL,
  `upload_time` datetime DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户头像记录表';

-- ----------------------------
-- 4. 系统监控：操作日志、登录日志
-- ----------------------------
DROP TABLE IF EXISTS `log_oper`;
CREATE TABLE `log_oper` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `user_id` varchar(64) DEFAULT NULL,
  `user_code` varchar(100) DEFAULT NULL,
  `user_name` varchar(200) DEFAULT NULL,
  `module_code` varchar(100) DEFAULT NULL,
  `module_name` varchar(200) DEFAULT NULL,
  `bus_type` varchar(50) DEFAULT NULL,
  `oper_type` varchar(50) DEFAULT NULL,
  `device_type` varchar(20) DEFAULT NULL,
  `client_ip` varchar(100) DEFAULT NULL,
  `client_code` varchar(100) DEFAULT NULL,
  `req_url` varchar(500) DEFAULT NULL,
  `req_method` varchar(20) DEFAULT NULL,
  `req_param` text,
  `result` varchar(20) DEFAULT NULL,
  `json_result` text,
  `oper_time` datetime DEFAULT NULL,
  `cost_time` bigint(20) DEFAULT NULL,
  `tenant_id` varchar(64) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_log_oper_time` (`oper_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='操作日志表';

DROP TABLE IF EXISTS `log_login`;
CREATE TABLE `log_login` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `user_id` varchar(64) DEFAULT NULL,
  `user_code` varchar(100) DEFAULT NULL,
  `user_name` varchar(200) DEFAULT NULL,
  `client_code` varchar(100) DEFAULT NULL,
  `grant_type` varchar(100) DEFAULT NULL,
  `device_type` varchar(20) DEFAULT NULL,
  `os` varchar(100) DEFAULT NULL,
  `ipaddr` varchar(100) DEFAULT NULL,
  `result` varchar(20) DEFAULT NULL,
  `message` varchar(500) DEFAULT NULL,
  `login_time` datetime DEFAULT NULL,
  `tenant_id` varchar(64) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_log_login_time` (`login_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='登录日志表';

-- ----------------------------
-- 5. 异步任务：Quartz 调度
-- ----------------------------
DROP TABLE IF EXISTS `sys_job`;
CREATE TABLE `sys_job` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `group` varchar(100) DEFAULT NULL COMMENT '任务组',
  `invoke` varchar(500) DEFAULT NULL COMMENT '调用目标',
  `expression` varchar(200) DEFAULT NULL COMMENT 'Cron表达式',
  `strategy` varchar(20) DEFAULT NULL COMMENT '错过执行策略',
  `concurrent` tinyint(1) DEFAULT '1' COMMENT '是否并发',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='定时任务表';

DROP TABLE IF EXISTS `sys_job_log`;
CREATE TABLE `sys_job_log` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `job_id` varchar(64) DEFAULT NULL,
  `job_name` varchar(200) DEFAULT NULL,
  `job_group` varchar(100) DEFAULT NULL,
  `invoke_target` varchar(500) DEFAULT NULL,
  `job_message` varchar(1000) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `exception_info` text,
  `start_time` datetime DEFAULT NULL,
  `stop_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_sys_job_log_job` (`job_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='定时任务日志表';

-- ----------------------------
-- 6. 流程管理：流程分类、模型、变量
-- ----------------------------
DROP TABLE IF EXISTS `wf_category`;
CREATE TABLE `wf_category` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='流程分类表';

DROP TABLE IF EXISTS `wf_model`;
CREATE TABLE `wf_model` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `code` varchar(100) DEFAULT NULL,
  `name` varchar(200) DEFAULT NULL,
  `status` varchar(20) DEFAULT NULL,
  `sort` int(11) DEFAULT NULL,
  `remark` varchar(500) DEFAULT NULL,
  `create_dept` varchar(64) DEFAULT NULL,
  `create_by` varchar(64) DEFAULT NULL,
  `create_time` datetime DEFAULT NULL,
  `update_by` varchar(64) DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `del_flag` tinyint(1) DEFAULT '0',
  `type` varchar(50) DEFAULT NULL COMMENT '流程类型',
  `category` varchar(64) DEFAULT NULL COMMENT '流程分类',
  `publish_id` varchar(100) DEFAULT NULL COMMENT ' Flowable 部署ID',
  `publish_time` datetime DEFAULT NULL COMMENT '发布时间',
  `bpmn_xml` mediumtext COMMENT 'BPMN XML',
  `diagram_type` varchar(50) DEFAULT NULL,
  `bind_form_type` int(11) DEFAULT NULL,
  `flow_type` int(11) DEFAULT NULL,
  `page_id` varchar(100) DEFAULT NULL,
  `default_form_id` varchar(100) DEFAULT NULL,
  `default_router_name` varchar(200) DEFAULT NULL,
  `encoded_rule` varchar(200) DEFAULT NULL,
  `extension_data` text,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='流程模型表';

DROP TABLE IF EXISTS `wf_model_variable`;
CREATE TABLE `wf_model_variable` (
  `id` varchar(64) NOT NULL COMMENT '主键',
  `model_id` varchar(64) DEFAULT NULL COMMENT '模型ID',
  `code` varchar(100) DEFAULT NULL COMMENT '变量编码',
  `name` varchar(200) DEFAULT NULL COMMENT '变量名称',
  `type` varchar(50) DEFAULT NULL COMMENT '变量类型',
  `builtin` tinyint(1) DEFAULT '0' COMMENT '是否内置',
  `datasource` varchar(200) DEFAULT NULL,
  `relation` varchar(200) DEFAULT NULL,
  `column_id` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `idx_wf_model_variable_model` (`model_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='流程模型变量表';

SET FOREIGN_KEY_CHECKS = 1;
