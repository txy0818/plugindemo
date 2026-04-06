package com.txy.clientdemo.infra.attribute;

import java.util.ArrayList;
import java.util.List;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public class SpuAttribute {
    public static final String ITEM_ID = "商品id";
    public static final String ITEM_NAME = "商品名称";
    public static final String SPU_DETAIL_IMG = "商品详情图";

    public static final String CATE_ID = "类目id";
    public static final String CATE_NAME = "类目名称";

    public static final List<String> spuAttributes = new ArrayList<>();
    public static final String uniqueAttribute = ITEM_ID;

    static {
        spuAttributes.add(ITEM_ID);
        spuAttributes.add(ITEM_NAME);
        spuAttributes.add(SPU_DETAIL_IMG);
        spuAttributes.add(CATE_ID);
        spuAttributes.add(CATE_NAME);
    }

}
