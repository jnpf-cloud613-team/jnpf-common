package jnpf.model.visualjson.analysis;

import jnpf.model.visualjson.FieLdsModel;
import jnpf.model.visualjson.config.HeaderModel;
import lombok.Data;

/**
 * 解析引擎
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/15 9:19
 */
@Data
public class FormColumnModel {

   private FieLdsModel fieLdsModel;

   private HeaderModel headerModel;
}
