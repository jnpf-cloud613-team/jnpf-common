package jnpf.util;

import jnpf.base.vo.DownloadVO;

/**
 * 导入导出工厂类
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date 2021-06-04
 */
public interface FileExport {

    /**
     *  导出
     * @param clazz         要转成Json的类
     * @param filePath      写入位置
     * @param fileName      文件名
     * @param tableName 表明
     * @return
     */
    DownloadVO exportFile(Object clazz, String filePath, String fileName, String tableName);

}
