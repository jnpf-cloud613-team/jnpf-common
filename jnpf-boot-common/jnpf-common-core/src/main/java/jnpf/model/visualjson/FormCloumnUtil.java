package jnpf.model.visualjson;

import cn.hutool.core.bean.BeanUtil;
import com.google.common.collect.ImmutableList;
import jnpf.model.visualjson.analysis.*;
import jnpf.model.visualjson.config.ConfigModel;
import jnpf.model.visualjson.config.HeaderModel;
import jnpf.util.JsonUtil;
import jnpf.util.StringUtil;
import jnpf.util.visiual.JnpfKeyConsts;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 在线工作流开发
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2019年9月27日 上午9:18
 */
public class FormCloumnUtil {

    FormCloumnUtil(){}

    /**
     * 引擎递归
     **/
    public static void recursionFormGen(RecursionForm recursionForm, List<FormAllModel> formAllModel) {
        List<TableModel> tableModelList = recursionForm.getTableModelList();
        List<FieLdsModel> list = recursionForm.getList();
        for (FieLdsModel item : list) {
            FieLdsModel fieLdsModel = BeanUtil.copyProperties(item, FieLdsModel.class);
            FormAllModel start = new FormAllModel();
            FormAllModel end = new FormAllModel();
            ConfigModel config = fieLdsModel.getConfig();
            String tipLable = StringUtil.isNotEmpty(config.getTipLabel()) ? config.getTipLabel().trim().replace("\r", "").replace("\n", " ") : config.getTipLabel();
            config.setTipLabel(tipLable);
            String visibility = config.getVisibility();
            multipleChoices(config);
            String jnpfkey = config.getJnpfKey();
            List<FieLdsModel> childrenList = config.getChildren();
            List<String> keyList = ImmutableList.of(FormEnum.ROW.getMessage(),
                    FormEnum.CARD.getMessage(),FormEnum.TAB.getMessage(),FormEnum.TAB_ITEM.getMessage(),
                    FormEnum.COLLAPSE.getMessage(),FormEnum.COLLAPSE_ITEM.getMessage(),FormEnum.TABLE_GRID.getMessage(),
                    FormEnum.TABLE_GRID_TR.getMessage(),FormEnum.TABLE_GRID_TD.getMessage(),FormEnum.STEPS.getMessage(),
                    FormEnum.STEP_ITEM.getMessage());
            boolean isEndJnpfKey = FormEnum.COLLAPSE_ITEM.getMessage().equals(jnpfkey)
                    || FormEnum.TAB_ITEM.getMessage().equals(jnpfkey) || FormEnum.STEP_ITEM.getMessage().equals(jnpfkey);
            if (keyList.contains(jnpfkey) || isEndJnpfKey) {
                String key = jnpfkey;
                if (FormEnum.COLLAPSE_ITEM.getMessage().equals(jnpfkey)) {
                    key = FormEnum.COLLAPSE.getMessage();
                }
                if (FormEnum.TAB_ITEM.getMessage().equals(jnpfkey)) {
                    key = FormEnum.TAB.getMessage();
                }
                if (FormEnum.STEP_ITEM.getMessage().equals(jnpfkey)) {
                    key = FormEnum.STEPS.getMessage();
                }
                //布局属性
                FormModel formModel = JsonUtil.getJsonToBean(fieLdsModel, FormModel.class);
                formModel.setSpan(config.getSpan());
                int activeId = 0;
                if (StringUtil.isNotEmpty(config.getActive())) {
                    List<FieLdsModel> children = config.getChildren();
                    for (int i = 0; i < children.size(); i++) {
                        String name = children.get(i).getName();
                        if (config.getActive().equals(name)) {
                            activeId = i;
                        }
                    }
                }
                formModel.setActiveIndex(activeId + "");
                formModel.setActive(config.getActive());
                formModel.setChildNum(config.getChildNum());
                formModel.setModel(config.getModel());
                formModel.setVisibility(config.getVisibility());
                formModel.setMerged(config.getMerged());
                formModel.setColspan(config.getColspan());
                formModel.setRowspan(config.getRowspan());
                formModel.setRowType(config.getRowType());
                formModel.setBorderType(config.getBorderType());
                formModel.setBorderWidth(config.getBorderWidth());
                formModel.setBorderColor(config.getBorderColor());
                String outermost = !isEndJnpfKey ? "0" : "1";
                if (FormEnum.TAB.getMessage().equals(key) || FormEnum.COLLAPSE.getMessage().equals(key) || FormEnum.STEPS.getMessage().equals(key)) {
                    if (!isEndJnpfKey) {
                        String chidModel = "active" + key + formModel.getConfig().getFormId();
                        formModel.setModel(chidModel);
                        for (int i = 0; i < childrenList.size(); i++) {
                            FieLdsModel childModel = childrenList.get(i);
                            ConfigModel childConfig = childModel.getConfig();
                            childConfig.setVisibility(visibility);
                            childConfig.setModel(chidModel);
                            childConfig.setChildNum(i);
                            multipleChoices(childConfig);
                            childModel.setConfig(childConfig);
                        }
                        formModel.setChildren(childrenList);
                    }
                    formModel.setOutermost(outermost);
                }
                start.setJnpfKey(key);
                start.setFormModel(formModel);
                formAllModel.add(start);
                RecursionForm recursion = new RecursionForm(childrenList, tableModelList);
                recursionFormGen(recursion, formAllModel);
                end.setIsEnd("1");
                end.setJnpfKey(key);
                //折叠、标签的判断里层还是外层
                FormModel endFormModel = new FormModel();
                endFormModel.setOutermost(outermost);
                endFormModel.setConfig(config);
                end.setFormModel(endFormModel);
                formAllModel.add(end);
            } else if (FormEnum.TABLE.getMessage().equals(jnpfkey)) {
                tableModel(fieLdsModel, formAllModel);
            } else if (FormEnum.isModel(jnpfkey)) {
                FormModel formModel = JsonUtil.getJsonToBean(fieLdsModel, FormModel.class);
                formModel.setVisibility(fieLdsModel.getConfig().getVisibility());
                start.setJnpfKey(jnpfkey);
                start.setFormModel(formModel);
                formAllModel.add(start);
            } else {
                model(fieLdsModel, formAllModel, tableModelList);
            }
        }
        for (FormAllModel formModel : formAllModel) {
            if (FormEnum.MAST.getMessage().equals(formModel.getJnpfKey())) {
                setRelationFieldAttr(formAllModel, formModel.getFormColumnModel().getFieLdsModel());
            } else if (FormEnum.MAST_TABLE.getMessage().equals(formModel.getJnpfKey())) {
                setRelationFieldAttr(formAllModel, formModel.getFormMastTableModel().getMastTable().getFieLdsModel());
            }
        }
    }

    /**
     * 多端选择
     *
     * @param configModel
     * @return
     */
    private static ConfigModel multipleChoices(ConfigModel configModel) {
        String visibility = configModel.getVisibility();
        if (Objects.nonNull(visibility)) {
            configModel.setApp(visibility.contains("app"));
            configModel.setPc(visibility.contains("pc"));
        }
        return configModel;
    }

    /**
     * 主表属性添加
     **/
    private static void model(FieLdsModel fieLdsModel, List<FormAllModel> formAllModel, List<TableModel> tableModelList) {
        FormColumnModel mastModel = formModel(fieLdsModel);
        FormAllModel formModel = new FormAllModel();
        formModel.setJnpfKey(FormEnum.MAST.getMessage());
        formModel.setFormColumnModel(mastModel);
        if (!tableModelList.isEmpty()) {
            TableModel tableModel = tableModelList.stream().filter(t -> t.getTable().equals(fieLdsModel.getConfig().getTableName())).findFirst().orElse(null);
            if (tableModel == null) {
                Optional<TableModel> first = tableModelList.stream().filter(t -> "1".equals(t.getTypeId())).findFirst();
                if (first.isPresent()) {
                    tableModel = first.get();
                }
            }
            if (tableModel!=null) {
                String type = tableModel.getTypeId();
                if ("1".equals(type)) {
                    mastModel.getFieLdsModel().getConfig().setTableName(tableModel.getTable());
                    formModel.setFormColumnModel(mastModel);
                    formAllModel.add(formModel);
                } else {
                    mastTable(tableModel, fieLdsModel, formAllModel);
                }
            }
        } else {
            formAllModel.add(formModel);
        }
    }

    /**
     * 主表的属性是子表字段
     */
    private static void mastTable(TableModel tableModel, FieLdsModel fieLdsModel, List<FormAllModel> formAllModel) {
        FormMastTableModel childModel = new FormMastTableModel();
        String vModel = fieLdsModel.getVModel();
        List<TableFields> tableFieldsList = tableModel.getFields();
        String mastKey = "jnpf_" + tableModel.getTable() + "_jnpf_";
        TableFields tableFields = tableFieldsList.stream().filter(t -> StringUtil.isNotEmpty(vModel) && vModel.equals(mastKey + t.getField())).findFirst().orElse(null);
        FormAllModel formModel = new FormAllModel();
        formModel.setJnpfKey(FormEnum.MAST_TABLE.getMessage());
        if (tableFields != null) {
            childModel.setTable(tableModel.getTable());
            formModel.setFormMastTableModel(childModel);
            childModel.setField(tableFields.getField());
            childModel.setVModel(vModel);
        }
        FormColumnModel mastTable = formModel(fieLdsModel);
        childModel.setMastTable(mastTable);
        formAllModel.add(formModel);
    }

    /**
     * 子表表属性添加
     **/
    private static void tableModel(FieLdsModel model, List<FormAllModel> formAllModel) {
        List<FormColumnModel> childList = new ArrayList<>();
        ConfigModel config = model.getConfig();
        List<FieLdsModel> childModelList = config.getChildren();
        List<FormColumnModel> childFieldList = new ArrayList<>();
        List<HeaderModel> complexHeaderList = config.getComplexHeaderList();
        String table = model.getVModel();
        List<String> summaryField = StringUtil.isNotEmpty(model.getSummaryField()) ? JsonUtil.getJsonToList(model.getSummaryField(), String.class) : new ArrayList<>();
        Map<String, String> summaryName = new HashMap<>();
        for (int i = 0; i < childModelList.size(); i++) {
            FieLdsModel childmodel = childModelList.get(i);
            String vModel = childmodel.getVModel();
            FormColumnModel childModel = formModel(childmodel);
            boolean isSummary = summaryField.contains(vModel);
            if (isSummary) {
                summaryName.put(vModel, childmodel.getConfig().getLabel());
            }
            relationModel(childModelList, childmodel);
            String tableFixed = childModel.getFieLdsModel().getConfig().getTableFixed();
            //子表复杂表头不能包含冻结字段
            if (tableFixed == null || "none".equals(tableFixed)) {
                for (HeaderModel headerModelList : complexHeaderList) {
                    List<FormColumnModel> headerFieldList = headerModelList.getChildList();
                    if (headerModelList.getChildColumns().contains(vModel)) {
                        headerFieldList.add(childModel);
                    }
                    if (!headerFieldList.isEmpty()) {
                        headerModelList.setChildList(headerFieldList);
                    }
                }
            }
            childList.add(childModel);
        }

        //复杂表头抽取排序
        List<HeaderModel> headerList = new ArrayList<>();
        Map<String, HeaderModel> firstField = new HashMap<>();
        List<String> complexAllKey = new ArrayList<>();
        for (HeaderModel headerModel : complexHeaderList) {
            List<FormColumnModel> headerChildListAll = headerModel.getChildList();
            List<FormColumnModel> headerChildList = new ArrayList<>();
            for (String item : headerModel.getChildColumns()) {
                FormColumnModel columnModel = headerChildListAll.stream().filter(t -> item.equals(t.getFieLdsModel().getVModel())).findFirst().orElse(null);
                if (columnModel != null) {
                    ConfigModel headerConfig = columnModel.getFieLdsModel().getConfig();
                    Boolean noShow = headerConfig.getNoShow();
                    if (Boolean.FALSE.equals(noShow)) {
                        complexAllKey.add(columnModel.getFieLdsModel().getVModel());
                        headerChildList.add(columnModel);
                    }
                }
            }
            headerModel.setChildList(headerChildList);
            if (!headerChildList.isEmpty()) {
                firstField.put(headerChildList.get(0).getFieLdsModel().getVModel(), headerModel);
                headerList.add(headerModel);
            }
        }
        //重整子表列表(复杂表头和列表同列)
        for (FormColumnModel item : childList) {
            if (complexAllKey.contains(item.getFieLdsModel().getVModel())) {
                if (firstField.get(item.getFieLdsModel().getVModel()) != null) {
                    FormColumnModel itemnew = new FormColumnModel();
                    itemnew.setHeaderModel(firstField.get(item.getFieLdsModel().getVModel()));
                    childFieldList.add(itemnew);
                }
            } else {
                childFieldList.add(item);
            }
        }

        multipleChoices(config);
        FormColumnTableModel tableModel = JsonUtil.getJsonToBean(config, FormColumnTableModel.class);
        String tipLable = StringUtil.isNotEmpty(tableModel.getTipLabel()) ? tableModel.getTipLabel().trim().replace("\r", "").replace("\n", " ") : tableModel.getTipLabel();
        tableModel.setTipLabel(tipLable);
        tableModel.setTableModel(table);
        tableModel.setChildList(childList);
        tableModel.setComplexHeaderList(headerList);
        tableModel.setChildFieldList(childFieldList);
        tableModel.setShowSummary(model.getShowSummary());
        tableModel.setSummaryField(JsonUtil.getObjectToString(summaryField));
        tableModel.setSummaryFieldName(JsonUtil.getObjectToString(summaryName));
        tableModel.setThousands(model.isThousands());
        tableModel.setVisibility(config.getVisibility());
        tableModel.setColumnBtnsList(model.getColumnBtnsList());
        tableModel.setFooterBtnsList(model.getFooterBtnsList());
        tableModel.setLayoutType(model.getLayoutType());
        tableModel.setDefaultExpandAll(model.getDefaultExpandAll());
        tableModel.setDisabled(model.getDisabled());
        tableModel.setIsNumLimit(model.getIsNumLimit());
        tableModel.setNumLimit(model.getNumLimit());
        tableModel.setHasPage(model.getHasPage());
        tableModel.setPageSize(model.getPageSize());
        FormAllModel formModel = new FormAllModel();
        formModel.setJnpfKey(FormEnum.TABLE.getMessage());
        formModel.setChildList(tableModel);
        formAllModel.add(formModel);
    }

    private static void relationModel(List<FieLdsModel> childModelList, FieLdsModel childmodel) {
        ConfigModel config = childmodel.getConfig();
        String jnpfkey = config.getJnpfKey();
        String startRelationField = config.getStartRelationField();
        String endRelationField = config.getEndRelationField();
        String childRelationField = childmodel.getRelationField();
        if (FormEnum.RELATION_FORM_ATTR.getMessage().equals(jnpfkey) || FormEnum.POPUP_ATTR.getMessage().equals(jnpfkey)) {
            String relationField = childmodel.getRelationField().split("_jnpfTable_")[0];
            FieLdsModel child = childModelList.stream().filter(t -> relationField.equals(t.getVModel())).findFirst().orElse(null);
            if (child != null) {
                childmodel.setInterfaceId(child.getInterfaceId());
                childmodel.setModelId(child.getModelId());
                childmodel.setPropsValue(child.getPropsValue());
                if (StringUtil.isEmpty(childmodel.getRelationFieldSource())) {
                    childmodel.setRelationFieldSource(childmodel.getRelationField());
                }
                if (Objects.equals(0, childmodel.getIsStorage())) {
                    childmodel.getConfig().setNoShow(child.getConfig().getNoShow());
                }
                childmodel.setRelationField(relationField);
            }
        }
        if (JnpfKeyConsts.USERSELECT.equals(jnpfkey) && StringUtil.isNotEmpty(childRelationField)) {
            String[] relationField = childRelationField.split("-");
            if (relationField.length > 1) {
                childmodel.setRelationField(relationField[1]);
            }
            childmodel.setRelationChild(relationField.length > 1);
        }
        if (JnpfKeyConsts.DATE.equals(jnpfkey) || JnpfKeyConsts.TIME.equals(jnpfkey)) {
            if (StringUtil.isNotEmpty(startRelationField)) {
                String[] relationField = startRelationField.split("-");
                if (relationField.length > 1) {
                    childmodel.getConfig().setStartRelationField(relationField[1]);
                }
                childmodel.getConfig().setStartChild(relationField.length > 1);
            }
            if (StringUtil.isNotEmpty(endRelationField)) {
                String[] relationField = endRelationField.split("-");
                if (relationField.length > 1) {
                    childmodel.getConfig().setEndRelationField(relationField[1]);
                }
                childmodel.getConfig().setEndRChild(relationField.length > 1);
            }
        }
    }

    /**
     * 属性赋值
     **/
    private static FormColumnModel formModel(FieLdsModel model) {
        ConfigModel configModel = model.getConfig();
        multipleChoices(configModel);
        if (configModel.getDefaultValue() instanceof String) {
            configModel.setValueType("String");
        }
        if (configModel.getDefaultValue() == null) {
            configModel.setValueType("undefined");
        }
        FormColumnModel formColumnModel = new FormColumnModel();
        formColumnModel.setFieLdsModel(model);
        return formColumnModel;
    }

    /**
     * 判断重复子表
     *
     * @return
     */
    public static boolean repetition(RecursionForm recursionForm, List<FormAllModel> formAllModel) {
        boolean flag = false;
        List<TableModel> tableModelList = recursionForm.getTableModelList();
        recursionForm(recursionForm, formAllModel);
        if (!tableModelList.isEmpty()) {
            List<FormAllModel> tables = formAllModel.stream().filter(t -> FormEnum.TABLE.getMessage().equals(t.getJnpfKey())).collect(Collectors.toList());
            List<FormAllModel> mastTable = formAllModel.stream().filter(t -> FormEnum.MAST_TABLE.getMessage().equals(t.getJnpfKey())).collect(Collectors.toList());
            List<String> tableList = tables.stream().map(t -> t.getChildList().getTableName()).collect(Collectors.toList());
            List<String> mastTableList = mastTable.stream().map(t -> t.getFormMastTableModel().getTable()).collect(Collectors.toList());
            flag = tableList.stream().anyMatch(mastTableList::contains);
        }
        return flag;
    }

    /**
     * 获取关联表单字段信息
     *
     * @param
     * @return
     * @copyright 引迈信息技术有限公司
     * @date 2023/3/29
     */
    private static void setRelationFieldAttr(List<FormAllModel> formAllModel, FieLdsModel formModel) {
        String jnpfkey = formModel.getConfig().getJnpfKey();
        if (FormEnum.RELATION_FORM_ATTR.getMessage().equals(jnpfkey) || FormEnum.POPUP_ATTR.getMessage().equals(jnpfkey)) {
            List<FieLdsModel> fieLdsModelList = new ArrayList<>();
            fieLdsModelList.addAll(formAllModel.stream().filter(t -> t.getFormColumnModel() != null).map(t -> t.getFormColumnModel().getFieLdsModel()).collect(Collectors.toList()));
            fieLdsModelList.addAll(formAllModel.stream().filter(t -> t.getFormMastTableModel() != null).map(t -> t.getFormMastTableModel().getMastTable().getFieLdsModel()).collect(Collectors.toList()));
            relationModel(fieLdsModelList, formModel);
        }
    }

    /**
     * 在线开发表单解析。（不包含布局控件）
     *
     * @param recursionForm
     * @param formAllModel
     */
    public static void recursionForm(RecursionForm recursionForm, List<FormAllModel> formAllModel) {
        recursionFormOnline(recursionForm, formAllModel, true);
    }

    public static void recursionFormOnline(RecursionForm recursionForm, List<FormAllModel> formAllModel, boolean flag) {
        List<TableModel> tableModelList = recursionForm.getTableModelList();
        List<FieLdsModel> list = recursionForm.getList();
        for (FieLdsModel item : list) {
            FieLdsModel fieLdsModel = BeanUtil.copyProperties(item, FieLdsModel.class);
            ConfigModel config = fieLdsModel.getConfig();
            String jnpfkey = config.getJnpfKey();
            if (FormEnum.isModel(jnpfkey)){
                continue;
            }
            List<FieLdsModel> childrenList = config.getChildren();
            List<String> keyList = ImmutableList.of(FormEnum.ROW.getMessage(),
                    FormEnum.CARD.getMessage(),FormEnum.TAB.getMessage(),FormEnum.TAB_ITEM.getMessage(),
                    FormEnum.COLLAPSE.getMessage(),FormEnum.COLLAPSE_ITEM.getMessage(),FormEnum.TABLE_GRID.getMessage(),
                    FormEnum.TABLE_GRID_TR.getMessage(),FormEnum.TABLE_GRID_TD.getMessage(),FormEnum.STEPS.getMessage(),
                    FormEnum.STEP_ITEM.getMessage());
            boolean isEndJnpfKey = FormEnum.COLLAPSE_ITEM.getMessage().equals(jnpfkey)
                    || FormEnum.TAB_ITEM.getMessage().equals(jnpfkey) || FormEnum.STEP_ITEM.getMessage().equals(jnpfkey);
            if (keyList.contains(jnpfkey) || isEndJnpfKey) {
                RecursionForm recursion = new RecursionForm(childrenList, tableModelList);
                recursionFormOnline(recursion, formAllModel, false);
            } else if (FormEnum.TABLE.getMessage().equals(jnpfkey)) {
                tableModel(fieLdsModel, formAllModel);
            }  else {
                model(fieLdsModel, formAllModel, tableModelList);
            }
        }
        if (flag) {
            for (FormAllModel formModel : formAllModel) {
                if (FormEnum.MAST.getMessage().equals(formModel.getJnpfKey())) {
                    setRelationFieldAttr(formAllModel, formModel.getFormColumnModel().getFieLdsModel());
                } else if (FormEnum.MAST_TABLE.getMessage().equals(formModel.getJnpfKey())) {
                    setRelationFieldAttr(formAllModel, formModel.getFormMastTableModel().getMastTable().getFieLdsModel());
                }
            }
        }
    }
}
