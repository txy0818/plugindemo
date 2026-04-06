package com.txy.maindemo.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Author tianxinyu
 * @Create 2026-03-01
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PayLoad {
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String actionCode;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<String> selectedRightIds;
}
