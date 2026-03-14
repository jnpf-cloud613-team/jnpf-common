package jnpf.database.sql.model;

import jnpf.exception.DataException;
import lombok.*;
import org.springframework.stereotype.Component;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

/**
 * 打印SQL语句功能类
 *
 * @author JNPF开发平台组 YanYu
 * @version v3.4.5
 * @copyrignt 引迈信息技术有限公司
 * @date 2022-12-06
 */
@Component
@ToString
@Data
public class SqlPrintHandler {

    /**
     * 打印使用的SQL
     */
    private StringBuilder sql = new StringBuilder();
    private StringBuilder sql2 = new StringBuilder();

    /**
     * 将要转换成的数据库类型
     */
    private String toDbType;

    /**
     * 创表开关
     */
    private Boolean creFlag = false;

    /**
     * 注释开关
     */
    private Boolean commentFlag = false;

    /**
     * 插入开关
     */
    private Boolean insertFlag = false;

    /**
     * 打印开关
     */
    private Boolean printFlag = false;

    /**
     * 执行开关
     */
    private Boolean executeFlag = true;

    /**
     * 文件
     */
    @Setter(value = AccessLevel.NONE)
    private File sqlFile;

    private File sqlFile2;

    /**
     * 开启打印状态
     */
    public void start(String outPath, Boolean creFlag, Boolean commentFlag, Boolean insertFlag, String toDbType)  {
        printFlag = true;
        this.executeFlag = false;
        this.sqlFile = formatOutPath(outPath);
        this.creFlag = creFlag;
        this.commentFlag = commentFlag;
        this.insertFlag = insertFlag;
        this.toDbType = toDbType;
    }

    /**
     * 格式化路径
     * @param outPath 输出路径
     */
    public static File formatOutPath(String outPath) {
        File file = new File(outPath);
        if(file.exists()){
            if(file.isDirectory()) {
                return file;
            }else if(file.isFile()){
                return new File(file.getParent());
            }else {
                throw new DataException("路径异常");
            }
        }else {
            boolean flag = file.mkdir();
            if(!flag) throw new DataException("路径异常");
            return file;
        }
    }

    /**
     * 关闭打印状态
     */
    public void close(){
        this.printFlag = false;
        this.creFlag = false;
        this.commentFlag = false;
        this.insertFlag = false;
        this.executeFlag = true;
        this.sqlFile = null;
        this.sqlFile2 = null;
        clear();
    }

    private void clear(){
        this.sql = new StringBuilder();
        this.sql2 = new StringBuilder();
    }

    public void setToDbType(String toDbType){
        this.toDbType = toDbType;
    }

    public void setFileName(String fileName){
        if(sqlFile.isFile()){
            sqlFile = new File(sqlFile.getPath().replace(sqlFile.getName(), fileName));
        }else if(this.sqlFile.isDirectory()){
            sqlFile = new File(sqlFile.getPath() +File.separator + fileName);
        }
    }


    public Boolean cretable(String sql){
        if(this.printFlag && this.creFlag) this.sql.append(sql).append(";\n");
        return this.printFlag;
    }

    public Boolean oracleAutoIncrement(String sql){
        if(Boolean.TRUE.equals(this.printFlag)) this.sql.append(sql).append(";\n");
        return this.printFlag;
    }

    public Boolean comment(String sql){
        if(this.printFlag && this.commentFlag) this.sql.append(sql).append(";\n");
        return this.printFlag;
    }

    public void deleteAllInfo(String sql){
        if(Boolean.TRUE.equals(this.insertFlag)) this.sql.append(sql).append(";\n");
    }

    public Boolean insert(String sql){
        if(this.printFlag && this.insertFlag) this.sql.append(sql);
        return this.printFlag;
    }

    /**
     * Oracle使用
     */
    public void updateClob(String sql){
        if(Boolean.TRUE.equals(this.insertFlag)) this.sql2.append(";\n/\n").append(sql);
    }

    public void tableInfo(String table){
        table = "-- ----------------------------\n" +
                "-- 表名：" + table + "\n" +
                "-- ----------------------------\n";
        if(Boolean.TRUE.equals(insertFlag)) this.sql.append(table);
    }

    public SqlPrintHandler append(String sql){
        if(Boolean.TRUE.equals(this.insertFlag)) this.sql.append(sql);
        return this;
    }

    public void print() throws IOException {
        if(Boolean.TRUE.equals(printFlag)){
            createSqlFile(sql.toString(), this.sqlFile);
        }
        // 打印完清理SQL语句
        clear();
    }

    private void createSqlFile(String outSql, File file) throws IOException {
        @Cleanup OutputStream outputStream = Files.newOutputStream(file.toPath());
        @Cleanup OutputStreamWriter writer = new OutputStreamWriter(outputStream, StandardCharsets.UTF_8);
        writer.append(outSql);
        writer.close();
    }


}
