package com.txy.clientdemo.infra;

import com.txy.clientdemo.infra.attribute.BrandAttribute;
import com.txy.clientdemo.infra.attribute.SkuAttribute;
import com.txy.clientdemo.infra.attribute.SpuAttribute;

import java.util.List;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public enum TaskType {
    SPU("spu打标", SpuAttribute.spuAttributes, SpuAttribute.uniqueAttribute),
    SKU("sku打标", SkuAttribute.skuAttributes, SkuAttribute.uniqueAttribute),
    BRAND("品牌打标", BrandAttribute.brandAttributes, BrandAttribute.uniqueAttribute);

    private String desc;
    private List<String> commonAttribute;
    private String uniqueAttribute;
    TaskType(String desc, List<String> commonAttribute, String uniqueAttribute) {
        this.desc = desc;
        this.commonAttribute = commonAttribute;
        this.uniqueAttribute = uniqueAttribute;
    }

    public static String getDesc(TaskType taskType) {
        return taskType.desc;
    }

    public static List<String> getCommonAttribute(TaskType taskType) {
        return taskType.commonAttribute;
    }

    public static String getUniqueAttribute(TaskType taskType) {
        return taskType.uniqueAttribute;
    }

    public static TaskType getTypeByName(String type) {
        for (TaskType taskType : TaskType.values()) {
            if (taskType.name().equals(type)) {
                return taskType;
            }
        }
        return null;
    }

    public static TaskType getType(String desc) {
        for (TaskType taskType : TaskType.values()) {
            if (taskType.desc.equals(desc)) {
                return taskType;
            }
        }
        return null;
    }

}
