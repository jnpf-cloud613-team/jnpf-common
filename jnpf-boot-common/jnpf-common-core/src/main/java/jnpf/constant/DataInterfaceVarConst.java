package jnpf.constant;

/**
 * 接口数据配置系统变量
 *
 * @author JNPF开发平台组
 * @version V3.4.2
 * @copyright 引迈信息技术有限公司（https://www.jnpfsoft.com）
 * @date 2022/6、29
 */
public class DataInterfaceVarConst {

    private DataInterfaceVarConst(){}

    /**
     * 当前用户
     */
    public static final String USER = "@userId";
    /**
     * 当前用户及下属
     */
    public static final String USERANDSUB = "@userAndSub";
    /**
     * 当前用户及子孙下属
     */
    public static final String USERANDPROGENY = "@userAndProgeny";
    /**
     * 当前组织
     */
    public static final String ORG = "@organizeId";
    /**
     * 当前组织及子组织
     */
    public static final String ORGANDSUB = "@organizeAndSub";
    public static final String NEWORGANDSUB = "@organizationAndSub";
    /**
     * 当前组织及子孙组织
     */
    public static final String ORGANIZEANDPROGENY = "@organizeAndProgeny";
    public static final String NEWORGANIZEANDPROGENY = "@organizationAndProgeny";
    /**
     * 当前岗位
     */
    public static final String POSITIONID = "@positionId";
    /**
     * 当前岗位
     */
    public static final String POSITIONANDSUB = "@positionAndSub";
    /**
     * 当前岗位
     */
    public static final String POSITIONANDPROGENY = "@positionAndProgeny";





    /**
     * 当前分管组织
     */
    public static final String CHARORG = "@branchManageOrganize";

    /**
     * 页行数
     */
    public static final String PAGESIZE = "@pageSize";
    /**
     * 关键字
     */
    public static final String KEYWORD = "@keyword";
    /**
     * 当前页
     */
    public static final String CURRENTPAGE = "@currentPage";
    /**
     * 条数
     */
    public static final String OFFSETSIZE = "@offsetSize";
    /**
     * 当前分管组织及子组织
     */
    public static final String SHOWKEY = "@showKey";
    /**
     * 当前分管组织及子组织
     */
    public static final String SHOWVALUE = "@showValue";
    /**
     * 生成雪花id
     */
    public static final String ID = "@snowFlakeID";
    /**
     * 每次生成新的雪花id
     */
    public static final String ID_LOT = "@lotSnowID";
    /**
     * 表单id
     */
    public static final String FORM_ID = "@formId";
    /**
     * 当前部门
     */
    public static final String DEPID = "@depId";

    /**
     * 当前部门及下级部门
     */
    public static final String DEPANDSUBORDINATES = "@depAndSubordinates";
    /**
     * 当前时间
     */
    public static final String CURRENTTIME = "@currentTime";
}
