package jnpf.util;

import java.util.List;

/**
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/16 10:51
 */
public class PageUtil {

    PageUtil(){}
    /**
     * 自定义分页
     * @param page
     * @param pageSize
     * @param list
     * @return
     */
    public static <T> List<T> getListPage(int page, int pageSize, List<T> list) {
        if (list == null || list.isEmpty()) {
            return list;
        }
        int totalCount = list.size();
        page = page - 1;
        int fromIndex = page * pageSize;
        if (fromIndex >= totalCount) {
            return list;
        }
        int toIndex = ((page + 1) * pageSize);
        if (toIndex > totalCount) {
            toIndex = totalCount;
        }
        return list.subList(fromIndex, toIndex);
    }
}
