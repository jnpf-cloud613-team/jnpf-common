package jnpf.database.model.query;

import jnpf.emnus.SearchMethodEnum;
import jnpf.model.visualjson.FieLdsModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 高级查询
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date  2022/6/1
 */
@Data
public class SuperQueryJsonModel {
	private String logic = SearchMethodEnum.AND.getSymbol();
	private List<FieLdsModel> groups = new ArrayList<>();
}
