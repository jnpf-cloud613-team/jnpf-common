package jnpf.database.model.query;

import jnpf.emnus.SearchMethodEnum;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class SuperJsonModel {
    private Boolean authorizeLogic = true;
    private String matchLogic = SearchMethodEnum.AND.getSymbol();
    private List<SuperQueryJsonModel> conditionList = new ArrayList<>();
}
