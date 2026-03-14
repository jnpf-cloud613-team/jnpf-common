package jnpf.database.model.query;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * 高级查询（代码生成器）
 *
 * @author JNPF开发平台组
 * @version V3.4.2
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date  2022/6/23
 */
@Data
@AllArgsConstructor
public class SuperQueryConditionModel<T> {
	private QueryWrapper<T> obj;
	private List<ConditionJsonModel> conditionList;
	private String matchLogic;
	private String tableName;
}
