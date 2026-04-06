package com.txy.maindemo.resp.constants;


import com.txy.maindemo.resp.BaseResp;

/**
 * @Author tianxinyu
 * @Create 2026-01-08
 */
public class BaseRespConstant {
    public static final int SUCCESS = 1;
    public static final BaseResp PLUGIN_EXIST = new BaseResp(1, "插件已经存在");;

    public static BaseResp SUC = new BaseResp(1, "成功");

    // 一般失败
    public static final BaseResp FAIL = new BaseResp(2, "失败");

    // 参数非法
    public static final BaseResp PARAM_INVALID = new BaseResp(3, "参数非法");

    // 未登录 / 认证失败
    public static final BaseResp UNAUTHORIZED = new BaseResp(4, "未登录或认证失败");

    // 无权限
    public static final BaseResp FORBIDDEN = new BaseResp(5, "无权限");

    // 系统异常
    public static final BaseResp SYSTEM_ERROR = new BaseResp(6, "系统异常");

    // 数据不存在
    public static final BaseResp DATA_NOT_FOUND = new BaseResp(7, "数据不存在");

    // 示例插件相关状态
    public static final BaseResp PLUGIN_NOT_FOUND = new BaseResp(8, "插件未找到");
    public static final BaseResp PLUGIN_ALREADY_LOADED = new BaseResp(9, "插件已加载");

    public static final BaseResp PLUGIN_PROPS_NOT_FOUND = new BaseResp(8, "插件配置未找到");
    public static final BaseResp FAIL_UNKNOWN = new BaseResp(10, "未知错误");

    public static BaseResp failUnknown(String s) {
        return new BaseResp(100, s);
    }
}
