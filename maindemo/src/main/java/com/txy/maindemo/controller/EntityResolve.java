package com.txy.maindemo.controller;

import com.google.common.base.Preconditions;
import com.txy.clientdemo.infra.*;
import com.txy.clientdemo.plugin.IRenderPlugin;
import com.txy.clientdemo.plugin.IResolvePlugin;
import com.txy.maindemo.aspect.LogExecution;
import com.txy.maindemo.domain.Task;
import com.txy.maindemo.domain.TaskInfo;
import com.txy.maindemo.domain.TaskPhase;
import com.txy.maindemo.domain.TaskResult;
import com.txy.maindemo.domain.dto.PayLoad;
import com.txy.maindemo.factory.RenderPluginFactory;
import com.txy.maindemo.factory.ResolvePluginFactory;
import com.txy.maindemo.infra.MappingTaskView;
import com.txy.maindemo.req.*;
import com.txy.maindemo.resp.ClaimResp;
import com.txy.maindemo.resp.GetDataResp;
import com.txy.maindemo.resp.RenderResp;
import com.txy.maindemo.resp.ResolveResp;
import com.txy.maindemo.resp.constants.BaseRespConstant;
import com.txy.maindemo.service.TaskInfoService;
import com.txy.maindemo.service.TaskResultService;
import com.txy.maindemo.service.TaskService;
import com.txy.maindemo.utils.ObjectMapperUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @Author tianxinyu
 * @Create 2026-02-28
 */
@Slf4j
@RestController
@RequestMapping("/entity")
public class EntityResolve {

    @Autowired
    private TaskResultService taskResultService;

    @Autowired
    private TaskService taskService;

    @Autowired
    private TaskInfoService taskInfoService;
    @Autowired
    private ResolvePluginFactory resolvePluginFactory;
    @Autowired
    private RenderPluginFactory renderPluginFactory;

    /**
     * 模拟mq获取到数据，放到db和hbase中,用db模拟一下hbase
     *
     {
     "pluginName": "plugin_client",
     "batchId": 1,
     "taskType": "SPU",
     "content": {
     "item_id": "123",
     "item_name": "iphone手机16",
     "spu_img": [
     "https://cdn.nlark.com/yuque/0/2026/png/38890709/1767792026211-596490d3-89ae-4f73-beff-2ac69b4c228b.png"
     ],
     "cate_id": "1",
     "cate_name": "手机",
     "delivery": "中通",
     "right_items": [
     {
     "item_id": "456",
     "item_name": "苹果手机16",
     "spu_img": [
     "https://cdn.nlark.com/yuque/0/2026/png/38890709/1767791378561-35ab2423-2067-4e13-8640-3b0f86056ef0.png"
     ],
     "cate_id": "1",
     "cate_name": "手机",
     "delivery": "任意"
     },
     {
     "item_id": "799",
     "item_name": "iphone手机16",
     "spu_img": [
     "https://cdn.nlark.com/yuque/0/2026/png/38890709/1767791400726-68784182-0003-4e8e-af8c-3350652c6672.png"
     ],
     "cate_id": "1",
     "cate_name": "手机",
     "delivery": "邮政"
     }
     ]
     }
     }
     *
     * @param
     * @return
    {
    "pluginName": "plugin_client",
    "batchId": 1,
    "taskType": "SPU",
    "content": {
    "item_id": "123",
    "item_name": "iphone手机16",
    "sku_id": "SKU_001",
    "sku_name": "iphone手机16-128G",
    "sku_img": [
    "https://cdn.nlark.com/yuque/0/2026/png/38890709/1767792026211-596490d3-89ae-4f73-beff-2ac69b4c228b.png"
    ],
    "price": 6999,
    "right_items": [
    {
    "item_id": "456",
    "item_name": "苹果手机16",
    "sku_id": "SKU_002",
    "sku_name": "苹果手机16-256G",
    "sku_img": [
    "https://cdn.nlark.com/yuque/0/2026/png/38890709/1767791378561-35ab2423-2067-4e13-8640-3b0f86056ef0.png"
    ],
    "price": 7999
    },
    {
    "item_id": "799",
    "item_name": "iphone手机16",
    "sku_id": "SKU_003",
    "sku_name": "iphone手机16-512G",
    "sku_img": [
    "https://cdn.nlark.com/yuque/0/2026/png/38890709/1767791400726-68784182-0003-4e8e-af8c-3350652c6672.png"
    ],
    "price": 8999
    }
    ]
    }
    }
     */
    @LogExecution(returnType =  GetDataResp.class)
    @PostMapping("/getData")
    @Transactional
    public GetDataResp getData(@RequestBody GetDataReq getDataReq) {
        log.info("getDat，aReq:{}", ObjectMapperUtils.toJSON(getDataReq));
        Preconditions.checkArgument(StringUtils.isNotBlank(getDataReq.getPluginName()), "插件名称不能为空");
        Preconditions.checkArgument(StringUtils.isNotBlank(getDataReq.getTaskType()), "任务类型不能为空");
        Preconditions.checkArgument(StringUtils.isNotBlank(getDataReq.getContent()), "打标内容不能为空");
        Preconditions.checkArgument(getDataReq.getBatchId() != null && getDataReq.getBatchId() > 0, "批次号不合理");
        Long taskId = buildTask(getDataReq);
        log.info("taskId:{}", taskId);
        buildTaskInfo(taskId, getDataReq.getContent());
        return new GetDataResp(BaseRespConstant.SUC, taskId + "");
    }

    private void buildTaskInfo(Long id, String content) {
        TaskInfo taskInfo = new TaskInfo();
        taskInfo.setTaskId(id);
        taskInfo.setData(content);
        taskInfoService.upsertTaskInfo(taskInfo);
    }

    private Long buildTask(GetDataReq getDataReq) {
        Task task = new Task();
        task.setPluginName(getDataReq.getPluginName());
        task.setTaskType(getDataReq.getTaskType());
        task.setBatchId(getDataReq.getBatchId());
        task.setPhase(TaskPhase.CREATE.getPhase());
        task.setOperator("");
        taskService.insertTask(task);
        return task.getId();
    }


    /**
     * 渲染
     * @param renderReq
     * @return
     */
    @LogExecution(returnType =  RenderResp.class)
    @PostMapping("/render")
    public RenderResp render(@RequestBody RenderReq renderReq) {
        Preconditions.checkArgument(ObjectUtils.isNotEmpty(renderReq.getTaskId()) && renderReq.getTaskId() > 0, "任务id不合理");
        Task task = taskService.queryTaskById(renderReq.getTaskId());
        TaskInfo taskInfo = taskInfoService.queryTaskInfoByTaskId(renderReq.getTaskId());
        if (ObjectUtils.isEmpty(task) || ObjectUtils.isEmpty(taskInfo)) {
            return new RenderResp(BaseRespConstant.DATA_NOT_FOUND, new MappingTaskView());
        }
        log.info("task:{}", ObjectMapperUtils.toJSON(task));
        List<IRenderPlugin> pluginList = renderPluginFactory.getByName(task.getPluginName());
        if (CollectionUtils.isEmpty(pluginList)) {
            return new RenderResp(BaseRespConstant.PLUGIN_NOT_FOUND, new MappingTaskView());
        }
        Optional<IRenderPlugin> first = pluginList.stream().filter(plugin -> plugin.clientType().name().equals(task.getTaskType())).findFirst();
        if (!first.isPresent()) {
            return new RenderResp(BaseRespConstant.PLUGIN_PROPS_NOT_FOUND, new MappingTaskView());
        }
        TaskCommonView view = first.get().render(taskInfo.getData());
        MappingTaskView mappingTaskView = buildMappingTaskView(view, task);
        return new RenderResp(BaseRespConstant.SUC, mappingTaskView);
    }

    private MappingTaskView buildMappingTaskView(TaskCommonView view, Task task) {
        MappingTaskView mappingTaskView = new MappingTaskView();
        mappingTaskView.setTaskId(task.getId());
        mappingTaskView.setTaskType(task.getTaskType());

        Entity leftEntity = view.getLeftEntity();
        List<Attribute> attributes = leftEntity.getAttributes();
        if (CollectionUtils.isEmpty(attributes)) {
            return mappingTaskView;
        }
        mappingTaskView.setLeft(attributes.stream().collect(Collectors.toMap(Attribute::getKey, Attribute::getValue)));

        List<Entity> rightEntity = view.getRightEntity();
        if (CollectionUtils.isEmpty(rightEntity)) {
            return mappingTaskView;
        }
        mappingTaskView.setRights(rightEntity.stream().map(entity -> entity.getAttributes().stream().collect(Collectors.toMap(Attribute::getKey, Attribute::getValue))).collect(Collectors.toList()));

        mappingTaskView.setBatchId(task.getBatchId());
        return mappingTaskView;
    }

    /**
     {
        "taskId" : xxx,
        "actions" : [
            {
                "action" : "match",
                "rightIds" : ["456"]
            },
            {
                 "action" : "unmatch",
                 "rightIds" : ["799"]
            }
        ]
     }
     * @param resolveReq
     * @return
     */
    @LogExecution(returnType = ResolveResp.class)
    @PostMapping("/resolve")
    public ResolveResp resolve(@RequestBody ResolveReq resolveReq) {
        Preconditions.checkArgument(ObjectUtils.isNotEmpty(resolveReq.getTaskId()) && resolveReq.getTaskId() > 0, "任务id不合理");
        List<ActionDesc> actions = resolveReq.getActions();
        if (CollectionUtils.isEmpty(actions)) {
            return new ResolveResp(BaseRespConstant.PARAM_INVALID);
        }
        Task task = taskService.queryTaskById(resolveReq.getTaskId());
        TaskInfo taskInfo = taskInfoService.queryTaskInfoByTaskId(resolveReq.getTaskId());
        if (ObjectUtils.isEmpty(task) || ObjectUtils.isEmpty(taskInfo)) {
            return new ResolveResp(BaseRespConstant.DATA_NOT_FOUND);
        }
        List<IResolvePlugin> pluginList = resolvePluginFactory.getByName(task.getPluginName());
        if (CollectionUtils.isEmpty(pluginList)) {
            return new ResolveResp(BaseRespConstant.PLUGIN_NOT_FOUND);
        }
        Optional<IResolvePlugin> first = pluginList.stream().filter(plugin -> plugin.clientType().name().equals(task.getTaskType())).findFirst();
        if (!first.isPresent()) {
            return new ResolveResp(BaseRespConstant.PLUGIN_PROPS_NOT_FOUND);
        }
        List<TaskResult> taskResults = new ArrayList<>();
        for (ActionDesc action : actions) {
            TaskResult taskResult = new TaskResult();
            taskResult.setTaskId(task.getId());
            taskResult.setActionCode(action.getAction());
            PayLoad payLoad = new PayLoad();
            payLoad.setSelectedRightIds(action.getRightIds());
            taskResult.setPayload(ObjectMapperUtils.toJSON(payLoad));
            taskResult.setResultTime(System.currentTimeMillis());
            taskResults.add(taskResult);
        }
        for (TaskResult taskResult : taskResults) {
            taskResultService.upsertTaskResult(taskResult);
        }
        first.get().resolve(buildMappingResult(task, taskInfo, taskResults));
        return new ResolveResp(BaseRespConstant.SUC);
    }

    private MappingResult buildMappingResult(Task task, TaskInfo taskInfo, List<TaskResult> taskResults) {
        MappingResult mappingResult = new MappingResult();
        mappingResult.setId(task.getId());
        mappingResult.setBatchId(task.getBatchId());
        mappingResult.setPluginName(task.getPluginName());
        mappingResult.setTaskType(task.getTaskType());
        mappingResult.setContent(taskInfo.getData());

        RenderResp render = render(new RenderReq(task.getId()));
        Map<String, String> left = render.getMappingTaskView().getLeft();
        TaskType type = TaskType.getTypeByName(task.getTaskType());
        String uniqueAttribute = TaskType.getUniqueAttribute(type);
        mappingResult.setLeftId(left.getOrDefault(uniqueAttribute, "0"));

        mappingResult.setActionJson(taskResults.stream().collect(Collectors.toMap(TaskResult::getActionCode, TaskResult::getPayload)));
        return mappingResult;
    }

    @LogExecution(returnType = ClaimResp.class)
    @PostMapping("/claim")
    public ClaimResp claim(@RequestBody ClaimReq claimResp) {
        Preconditions.checkArgument(ObjectUtils.isNotEmpty(claimResp.getTaskId()) && claimResp.getTaskId() > 0, "任务id不合理");
        Task task = taskService.claimTask(claimResp.getTaskId(), claimResp.getOperator());
        return new ClaimResp(BaseRespConstant.SUC);
    }

}
