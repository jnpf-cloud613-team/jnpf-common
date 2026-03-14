package jnpf.database.plugins;

import com.baomidou.mybatisplus.extension.parser.JsqlParserGlobal;
import com.github.pagehelper.parser.SqlParser;
import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.parser.ParseException;
import net.sf.jsqlparser.statement.Statement;

/**
 * Pagehelper的JSqlParse改用MybatisPlus分页插件多线程解析
 */
public class CustomPagehelperSqlParser implements SqlParser {


    @Override
    public Statement parse(String statementReader) throws JSQLParserException, ParseException {
        return JsqlParserGlobal.parse(statementReader);
    }
}
