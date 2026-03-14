package jnpf.util;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 通用排序工具类
 *
 * @author JNPF开发平台组
 * @version v6.0.0
 * @copyright 引迈信息技术有限公司
 * @date 2025/9/5 10:29:28
 */
public class TopSortUtil {

    TopSortUtil(){}

    /**
     * 通用置顶排序方法
     *
     * @param list        待排序列表
     * @param topIds      置顶ID列表
     * @param idExtractor 从实体中提取ID的函数
     * @param <T>         实体类型
     * @return 排序后的列表
     */
    public static <T, V> List<T> sortByTopIds(List<T> list, List<V> topIds, Function<T, V> idExtractor) {
        // 创建ID到优先级的映射
        Map<V, Integer> priorityMap = new HashMap<>();
        for (int i = 0; i < topIds.size(); i++) {
            priorityMap.put(topIds.get(i), i);
        }

        return list.stream().sorted(Comparator
                .comparing((T item) -> !priorityMap.containsKey(idExtractor.apply(item)))
                .thenComparing(item -> priorityMap.getOrDefault(idExtractor.apply(item), Integer.MAX_VALUE))
        ).collect(Collectors.toList());
    }

    /**
     * 置顶排序并支持次级排序
     *
     * @param list                待排序列表
     * @param topIds              置顶ID列表
     * @param idExtractor         从实体中提取ID的函数
     * @param secondaryComparator 次级排序比较器
     * @param <T>                 实体类型
     * @param <ID>                ID类型
     * @return 排序后的列表
     */
    public static <T, V> List<T> sortByTopIds(List<T> list, List<V> topIds, Function<T, V> idExtractor, Comparator<T> secondaryComparator) {

        Map<V, Integer> priorityMap = new HashMap<>();
        for (int i = 0; i < topIds.size(); i++) {
            priorityMap.put(topIds.get(i), i);
        }

        return list.stream().sorted(Comparator
                .comparing((T item) -> !priorityMap.containsKey(idExtractor.apply(item)))
                .thenComparing(item -> priorityMap.getOrDefault(idExtractor.apply(item), Integer.MAX_VALUE))
                .thenComparing(secondaryComparator)
        ).collect(Collectors.toList());
    }
}
