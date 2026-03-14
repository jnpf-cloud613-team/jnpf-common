package jnpf.model.visualjson.analysis;

import jnpf.model.visualjson.FieLdsModel;
import lombok.Data;

import java.util.List;

/**
 * 解析引擎
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/15 9:19
 */
@Data
public class FormModel extends FieLdsModel {


    /**
     * 栅格
     */
    private Integer span;

    /**
     * 标签页
     */
    private String model;

    /**
     * 折叠、标签公用
     */
    private String active;
    private String activeIndex;

    /**判断折叠、标签是否最外层 0.不是 1.是**/
    private String outermost;

    /**
     * 折叠、标签公用的子节点
     */
    private List<FieLdsModel> children;


    /**
     * app代码生成器
     */
    private int childNum;

    private String visibility;

    private boolean merged;
    private String colspan;
    private String rowspan;
    private String rowType;

}
