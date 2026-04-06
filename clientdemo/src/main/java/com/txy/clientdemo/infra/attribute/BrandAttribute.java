package com.txy.clientdemo.infra.attribute;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Description: 业务方接入品牌的基本属性
 * @Author tianxinyu
 * @Create 2026-03-01
 */
public class BrandAttribute {
    public static final String BRAND = "品牌";
    public static final String BRAND_LEVEL = "品牌等级";
    public static final String BRAND_TYPE = "品牌类型";
    public static final String BRAND_TONE_SCORE = "品牌调性分";

    public static final List<String> brandAttributes = new ArrayList<>();
    public static final String uniqueAttribute = BRAND;

    static {
        brandAttributes.add(BRAND);
        brandAttributes.add(BRAND_LEVEL);
        brandAttributes.add(BRAND_TYPE);
        brandAttributes.add(BRAND_TONE_SCORE);
    }
}
