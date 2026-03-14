package jnpf.model.login;

import jnpf.util.DateUtil;

import java.util.Date;

public class LoginConfigModelParent {


    public String getMessage() {
        String message = "";
        if (System.getProperty("date_after") != null) {
            Date after = new Date(Long.parseLong(System.getProperty("date_after")));
            Date now = new Date();
            if (DateUtil.getDiffDays(now, after) < 15) {
                message = String.format("授权将于【%s】到期, 请提前联系销售人员。", DateUtil.dateToString(after, "yyyy-MM-dd HH:mm"));
            }
        }
        return message;
    }

}
