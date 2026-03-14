package jnpf.database.model.page;
import lombok.Data;

import java.util.List;

/**
 * jdbc分页模型
 *
 * @author JNPF开发平台组 YanYu
 * @version V3.2.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/11/3
 */
@Data
public class JdbcPageMod {

    /**
     * 页面大小
     */
    private Integer pageSize;

    /**
     * 当前页
     */
    private Integer currentPage;

    /**
     * 数据总条数
     */
    private Integer totalRecord;

    /**
     * 数据
     */
    private List<?> dataList;

}
