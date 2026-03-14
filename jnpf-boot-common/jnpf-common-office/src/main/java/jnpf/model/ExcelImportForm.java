package jnpf.model;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 导入数据表单
 *
 * @author JNPF开发平台组
 * @version v5.0.0
 * @copyright 引迈信息技术有限公司
 * @date 2024/5/18 11:45:52
 */
@Data
public class ExcelImportForm {
    /**
     * 数据数组
     */
    private List<Map<String, Object>> list;
    /**
     * 菜单ID
     */
    private String menuId;

    /**
     * 跳过数据预览
     */
    private boolean type;

    /**
     * 文件名称
     */
    private String fileName;
}
