package jnpf.database.plugins;

import com.alibaba.druid.filter.encoding.EncodingConvertFilter;


/**
 * 数据库转码
 * National类型不转码, 一般情况编码不一致, NVarchar之类的
 * 如需转码， 添加新的配置， 重现getN开头的方法
 * @author JNPF开发平台组
 * @user N
 * @copyright 引迈信息技术有限公司
 * @date 2025/08/26 15:00
 */
public class MyEncodingConvertFilter extends EncodingConvertFilter {

}
