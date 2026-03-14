package jnpf.properties;


import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * 放行的url
 * 由下方的URL列表加上配置里的URL组合
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date 2021-03-24
 */
public class GatewayWhite {

    public static final String PREFIX = "gateway";

    private final List<String> innerExcludeUrl = new ArrayList<>();

    /**
     * 不验证Token, 记录访问
     */
    private final List<String> innerWhiteUrl = new ArrayList<>();

    /**
     * 禁止访问
     */
    private final List<String> innerBlockUrl = new ArrayList<>();

    /**
     * 禁止访问地址的白名单IP
     * startsWith匹配, 访问IP.startsWith(whiteIP)
     */
    private final List<String> innerWhiteIp = new ArrayList<>();


    /**
     * 放行不记录
     */
    @Getter
    private final List<String> excludeUrl = new ArrayList<>();

    /**
     * 不验证Token, 记录访问
     */
    @Getter
    private final List<String> whiteUrl = new ArrayList<>();

    /**
     * 禁止访问
     */
    @Getter
    private final List<String> blockUrl = new ArrayList<>();

    /**
     * 禁止访问地址的白名单IP
     * startsWith匹配, 访问IP.startsWith(whiteIP)
     */
    @Getter
    private final List<String> whiteIp = new ArrayList<>();

    public GatewayWhite(){
        interceptPath();
        whitePath();
        excludePath();
        whiteIp();
    }

    public void setWhiteUrl(List<String> whiteUrl) {
        this.whiteUrl.clear();
        this.whiteUrl.addAll(innerWhiteUrl);
        this.whiteUrl.addAll(whiteUrl);
    }

    public void setBlockUrl(List<String> blockUrl) {
        this.blockUrl.clear();
        this.blockUrl.addAll(innerBlockUrl);
        this.blockUrl.addAll(blockUrl);
    }

    public void setExcludeUrl(List<String> excludeUrl) {
        this.excludeUrl.clear();
        this.excludeUrl.addAll(innerExcludeUrl);
        this.excludeUrl.addAll(excludeUrl);
    }

    public void setWhiteIp(List<String> whiteIp) {
        this.whiteIp.clear();
        this.whiteIp.addAll(innerWhiteIp);
        this.whiteIp.addAll(whiteIp);
    }

    protected void interceptPath() {
        innerBlockUrl.clear();
        innerBlockUrl.add("/actuator/**");
        innerBlockUrl.add("/api/*/actuator/**");
        innerBlockUrl.add("/doc.html");
        innerBlockUrl.add("/swagger-resources/**");
        innerBlockUrl.add("/swagger-ui/**");
        innerBlockUrl.add("/api/*/v?/api-docs/**");
        innerBlockUrl.add("/v?/api-docs/**");
    }

    protected void whitePath() {
        innerWhiteUrl.clear();
        //oauth
        innerWhiteUrl.add("/api/oauth/Login/**");
        innerWhiteUrl.add("/api/oauth/Logout/**");
        innerWhiteUrl.add("/api/oauth/resetOfficialPassword/**");
        innerWhiteUrl.add("/api/oauth/codeCertificate");
        innerWhiteUrl.add("/api/oauth/codeCertificateStatus/*");
        // APP
        innerWhiteUrl.add("/api/app/Version");

        //websocket
        innerWhiteUrl.add("/api/message/websocket/*");
        //大屏图片
        innerWhiteUrl.add("/api/file/VisusalImg/**");
        innerWhiteUrl.add("/api/blade-visual/map/data");
        innerWhiteUrl.add("/api/blade-visual/category/list");
        innerWhiteUrl.add("/api/blade-visual/visual/put-file/**");
        //数据地图
        innerWhiteUrl.add("/api/system/DataMap/**");
        //代码下载接口
        innerWhiteUrl.add("/api/visualdev/Generater/DownloadVisCode");
        //多租户
        innerWhiteUrl.add("/api/tenant/DbName/**");
        innerWhiteUrl.add("/api/tenant/login");
        innerWhiteUrl.add("/api/tenant/logout");
        //报表导出
        innerWhiteUrl.add("/api/Report/data/Download");
        //extend KK
        innerWhiteUrl.add("/api/extend/DocumentPreview/**");
        //file模块不拦截
        //文件下载接口
        innerWhiteUrl.add("/api/file/VisusalImg/**");
        innerWhiteUrl.add("/api/file/AppStartInfo/*");
        innerWhiteUrl.add("/api/file/Image/**");
        innerWhiteUrl.add("/api/file/Download");
        innerWhiteUrl.add("/api/file/ImageCode/**");

        innerWhiteUrl.add("/api/system/DictionaryData/*/Data/Selector");
        innerWhiteUrl.add("/api/datareport/pdf/show");
        innerWhiteUrl.add("/api/datareport/preview/loadPagePaper");
        innerWhiteUrl.add("/api/datareport/pdf");
        innerWhiteUrl.add("/api/datareport/word");
        innerWhiteUrl.add("/api/datareport/excel/**");
        innerWhiteUrl.add("/api/datareport/Data/*/Actions/Export");
        //报表模板导入
        innerWhiteUrl.add("/api/datareport/import");
        innerWhiteUrl.add("/api/system/DataInterface/*/Actions/Response");
        innerWhiteUrl.add("/api/system/DataInterface/Actions/GetAuth");
        //swagger3
        innerWhiteUrl.add("/doc.html");
        innerWhiteUrl.add("/webjars/**");
        innerWhiteUrl.add("/api/*/v?/api-docs/**");
        innerWhiteUrl.add("/v?/api-docs/**");
        innerWhiteUrl.add("/swagger-ui/**");
        innerWhiteUrl.add("/swagger-resources/**");

        innerWhiteUrl.add("/csrf");
        innerWhiteUrl.add("/api/oauth/ImageCode/**");
        innerWhiteUrl.add("/api/oauth/getConfig/*");
        innerWhiteUrl.add("/api/oauth/getLoginConfig");
        innerWhiteUrl.add("/api/oauth/getTicketStatus/*");
        innerWhiteUrl.add("/api/oauth/getTicket");
        //扫描登录放行调用接口
        innerWhiteUrl.add("/api/oauth/setCodeCertificateStatus/{ticket}/{status}");

        innerWhiteUrl.add("/api/message/ShortLink/**");
        innerWhiteUrl.add("/api/message/WechatOpen/token/**");

        //在线表单外链触发接口
        innerWhiteUrl.add("/api/visualdev/ShortLink/**");

        //webhook两个接口
        innerWhiteUrl.add("/api/visualdev/Hooks/*");
        innerWhiteUrl.add("/api/visualdev/Hooks/*/params/*");
        innerWhiteUrl.add("/api/workflow/Hooks/*");
        innerWhiteUrl.add("/api/workflow/task/Hooks");
        innerWhiteUrl.add("/api/workflow/Hooks/*/params/*");

        innerWhiteUrl.add("/api/system/Location/*");
        innerWhiteUrl.add("/api/*/white/**");
        innerWhiteUrl.add("/api/*/*/white/**");
        //申请租户
        innerWhiteUrl.add("/api/Saas/tenant/applyTenant");

        //租户
        innerWhiteUrl.add("/api/Saas/tenant/**");
        //租户验证链接接口
        innerWhiteUrl.add("/api/tenant/analysisUrl");
        //申请租户
        innerWhiteUrl.add("/api/oauth/apply/saas");

        //租户验证链接接口
        innerWhiteUrl.add("/api/tenant/analysisUrl");
        //申请租户短信验证码
        innerWhiteUrl.add("/api/oauth/mobilecode/saas");

        innerWhiteUrl.add("/api/Saas/tenant/InviteUrl");

        innerWhiteUrl.add("/api/system/tenant/saas/inviteurl");


    }

    protected void excludePath(){
        innerExcludeUrl.clear();
        innerExcludeUrl.add("/favicon.ico");
        innerExcludeUrl.add("/api/message/websocket/*");
    }

    protected void whiteIp(){
        innerWhiteIp.clear();
        innerWhiteIp.add("127.0.0.1");
    }

}
