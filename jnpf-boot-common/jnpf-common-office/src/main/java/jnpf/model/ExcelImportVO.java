package jnpf.model;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 导入结果展示对象
 *
 * @author JNPF开发平台组
 * @version v5.0.0
 * @copyright 引迈信息技术有限公司
 * @date 2024/5/18 11:44:31
 */
@Data
public class ExcelImportVO {
    /**
     * 导入成功条数
     */
    private int snum;
    /**
     * 导入失败条数
     */
    private int fnum;
    /**
     * 导入结果状态(0,成功  1，失败)
     */
    private int resultType;

    /**
     * 失败结果
     */
    private List<Map<String, Object>> failResult;

    /**
     * 失败结果
     */
    private List<Map<String, Object>> headerRow;
}
