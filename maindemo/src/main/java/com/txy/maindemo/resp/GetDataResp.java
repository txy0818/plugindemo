package com.txy.maindemo.resp;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Author tianxinyu
 * @Create 2026-02-28
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetDataResp {
    private BaseResp baseResp;
    private String res = "";
}
