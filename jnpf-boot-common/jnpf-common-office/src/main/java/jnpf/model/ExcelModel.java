package jnpf.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 表工具通用参数
 *
 * @author JNPF开发平台组
 * @version v5.0.0
 * @copyright 引迈信息技术有限公司
 * @date 2024/5/18 11:46:16
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExcelModel {
    /**
     * 选中得字段key
     */
    List<String> selectKey;
    /**
     * 控件信息
     */
    List<ExcelColumnAttr> models;

    /**
     * 一条数据
     */
    Map<String, Object> dataMap;

    /**
     * 下拉数据
     */
    private Map<String, String[]> optionMap;

    /**
     * excel抬头
     */
    private boolean hasHeader = false;

    /**
     * excel抬头-内容
     */
    private List<String> headerContent = new ArrayList<>();
}
