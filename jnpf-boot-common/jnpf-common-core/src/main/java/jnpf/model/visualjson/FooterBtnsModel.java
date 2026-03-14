package jnpf.model.visualjson;

import lombok.Data;

@Data
public class FooterBtnsModel {
    private String value;
    private String label;
    private String labelI18nCode;
    private Boolean show = true;
    private String btnType;
    private String btnIcon;
    private String actionConfig;
    private String showConfirm;
    private Integer actionType;
}
