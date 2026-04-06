package com.txy.clientdemo.infra.attribute;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public class SkuAttribute {
    public static final String ITEM_ID = "商品id";
    public static final String ITEM_NAME = "商品名称";
    public static final String SKU_ID = "商品SKU";
    public static final String SKU_NAME = "商品SKU名称";
    // ['xxx', 'xxx']
    public static final String SKU_DETAIL_IMG = "SKU详情图";

    public static final List<String> skuAttributes = new ArrayList<>();
    public static final String uniqueAttribute = SKU_ID;

    static {
        skuAttributes.add(ITEM_ID);
        skuAttributes.add(ITEM_NAME);
        skuAttributes.add(SKU_ID);
        skuAttributes.add(SKU_NAME);
        skuAttributes.add(SKU_DETAIL_IMG);
    }

}
