package jnpf.model.visualjson.analysis;

import com.google.common.collect.ImmutableList;

import java.util.List;

/**
 * 引擎模板
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2019年9月29日 上午9:18
 */
public enum FormEnum {

    //子表
    TABLE("table"),
    //主表
    MAST("mast"),
    //表单子表
    MAST_TABLE("mastTable"),

    //栅格
    ROW("row"),
    //折叠
    COLLAPSE("collapse"),
    COLLAPSE_ITEM("collapseItem"),
    //标签
    TAB("tab"),
    TAB_ITEM("tabItem"),
    //表格
    TABLE_GRID("tableGrid"),
    //表格
    TABLE_GRID_TR("tableGridTr"),
    //表格
    TABLE_GRID_TD("tableGridTd"),
    //卡片
    CARD("card"),

    //分组标题
    GROUP_TITLE("groupTitle"),
    //分割线
    DIVIDER("divider"),
    //文本
    JNPF_TEXT("text"),
    //按钮
    BUTTON("button"),
    //关联表单属性
    RELATION_FORM_ATTR("relationFormAttr"),
    //关联表单属性
    POPUP_ATTR("popupAttr"),
    // 条形码
    BARCODE("barcode"),
    // 连接
    LINK("link"),
    // 提示语
    ALERT("alert"),
    //二维码
    QR_CODE("qrcode"),

    STEPS("steps"),

    STEP_ITEM("stepItem");

    private String message;

    FormEnum(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    //无用的对象
    private static List<String> isNodeList = ImmutableList.of(FormEnum.GROUP_TITLE.getMessage()
            , FormEnum.DIVIDER.getMessage()
            , FormEnum.JNPF_TEXT.getMessage()
            , FormEnum.BUTTON.getMessage()
            , FormEnum.BARCODE.getMessage()
            , FormEnum.QR_CODE.getMessage()
            , FormEnum.ALERT.getMessage()
            , FormEnum.LINK.getMessage());


    public static boolean isModel(String value) {
        return isNodeList.contains(value);
    }


}
