package jnpf.model.visualjson.config;

import jnpf.model.visualjson.analysis.FormColumnModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class HeaderModel {
    private List<FormColumnModel> childList = new ArrayList<>();
    private List<String> childColumns = new ArrayList<>();
    private String fullName;
    private String fullNameI18nCode;
    private String id;
    private String align;
}
