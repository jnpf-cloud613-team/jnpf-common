package jnpf.base;

import jnpf.base.vo.PaginationVO;
import lombok.Data;

import java.util.List;

/**
 * 数据接口弹窗选择
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date 2021-12-31
 */
@Data
public class DataInterfacePageListVO<T> {
    private List<T> list;
    private PaginationVO pagination;
    private String dataProcessing;
}
