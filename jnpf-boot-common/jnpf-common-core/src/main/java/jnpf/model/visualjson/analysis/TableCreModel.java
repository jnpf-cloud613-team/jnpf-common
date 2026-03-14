package jnpf.model.visualjson.analysis;

import com.alibaba.fastjson.JSONArray;
import lombok.Data;

import java.util.List;

/**
 * 无表生成有表模型
 *
 * @author JNPF开发平台组
 * @version V3.4
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date  2022/5/10
 */
@Data
public class TableCreModel {
	private JSONArray jsonArray;
	private List<FormAllModel> formAllModel;
	private String table;
	private String linkId;
}
