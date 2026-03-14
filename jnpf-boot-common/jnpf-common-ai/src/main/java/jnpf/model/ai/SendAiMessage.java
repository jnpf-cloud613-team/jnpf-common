package jnpf.model.ai;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.Method;
import jnpf.constant.MsgCode;
import jnpf.exception.DataException;
import jnpf.util.JsonUtil;
import jnpf.util.StringUtil;

import java.util.ArrayList;
import java.util.List;

public class SendAiMessage {

    SendAiMessage(){}

    public static final String SYSTEM = "system";
    public static final String USER = "user";

    public static final String GEN_MODEL_COMPNENT = "- input - textarea - inputNumber - switch - radio - checkbox - select - datePicker - timePicker - uploadFile - uploadImg - colorPicker - rate - slider - editor - depSelect - posSelect - userSelect - roleSelect - areaSelect - signature - sign - location";

    public static final String GEN_MODEL_QUETION = "根据当前业务需求，设计相应的表单结构。请仅返回JSON数据，不包含其他任何形式的内容。预期结果是一个JSON数组，因涉及不同表单需求，故可能包含多个表单对象。请确保命名规避数据库与编程保留字。\n" +
            "所需表单应充分利用以下组件列表进行设计： " + GEN_MODEL_COMPNENT + "。\n" +
            "参考给定的JSON格式，属性包含：中文名（tableTitle)、英文名(tableName)、字段列表(fields)；字段列表是一个json数组，包含字段英文名(fieldName)、字段中文名(fieldTitle)等；" +
            "创建表单结构，示例如下： [ { \"tableTitle\": \"商城订单\", \"tableName\": \"online_order_form\", \"fields\": [ {\"fieldTitle\": \"订单编号\", \"fieldName\": \"order_id\", \"fieldDbType\": \"varchar\", \"fieldComponent\": \"input\"}, {\"fieldTitle\": \"订单状态\", \"fieldName\": \"order_status\", \"fieldDbType\": \"int\", \"fieldComponent\": \"radio\", \"fieldOptions\":[{\"id\":\"1\", \"fullName\":\"未付款\"},{\"id\":\"2\", \"fullName\":\"已付款\"}]}] }, { \"tableTitle\": \"订单商品明细\", \"tableName\": \"order_item_details\", \"fields\": [ {\"fieldTitle\": \"订单ID（外键）\", \"fieldName\": \"order_id_fk\", \"fieldDbType\": \"varchar\", \"fieldComponent\": \"input\"}, {\"fieldTitle\": \"商品名称\", \"fieldName\": \"product_name\", \"fieldDbType\": \"varchar\", \"fieldComponent\": \"input\"}, {\"fieldTitle\": \"商品数量\", \"fieldName\": \"quantity\", \"fieldDbType\": \"int\", \"fieldComponent\": \"inputNumber\"}] } ]\n" +
            "请依据实际业务逻辑，合理选择组件与字段类型，确保设计的表单既能满足数据收集需求，又便于用户操作。";

    public static final String GEN_FLOW_QUETION = "根据当前业务需求，设计相应的流程结构。请仅返回JSON数据，不包含其他任何形式的内容,预期结果是一个JSON数组。" +
            "参考给定的JSON格式，属性包含：节点（enCode)、类型(type)、名称(name)、下个节点(nextId)。" +
            "类型有 - start - user - end，必须有类型start开头，中间至少有一个类型user，最后类型end结束；下个节点是一个String的数组。" +
            "示例如下：[{\"enCode\": \"1\",\"type\": \"start\",\"name\": \"流程开始\",\"nextId\": [\"2\"]},{\"enCode\": \"2\",\"type\": \"user\",\"name\": \"审批\",\"nextId\": [\"3\"]},{\"enCode\": \"3\",\"type\": \"end\",\"name\": \"流程结束\",\"nextId\": []}]。" +
            "请依据实际业务逻辑，生成一个常见的流程设计。";

    public static AiReceiveModel sendMessageReceiver(AiSendModel sendModel, AiModel aiModel) {
        if (aiModel == null) {
            throw new DataException(MsgCode.SYS180.get());
        }
        String baseUrl = aiModel.getBaseUrl();
        String credential = aiModel.getCredential();
        String model = aiModel.getModel();
        AiReceiveModel receiveModel = null;
        if (StringUtil.isEmpty(baseUrl) || StringUtil.isEmpty(credential) || StringUtil.isEmpty(model)) {
            return receiveModel;
        }
        try {
            String json = aiHttp(baseUrl, sendModel, credential);
            receiveModel = JsonUtil.getJsonToBean(json, AiReceiveModel.class);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return receiveModel;
    }

    public static String sendMessage(List<Message> messageList, AiModel aiModel) {
        AiSendModel sendModel = new AiSendModel();
        sendModel.setMessages(messageList);
        return sendMessage(sendModel, aiModel);
    }

    public static String sendMessage(AiSendModel sendModel, AiModel aiModel) {
        if (aiModel == null) {
            throw new DataException(MsgCode.SYS180.get());
        }
        String baseUrl = aiModel.getBaseUrl();
        String credential = aiModel.getCredential();
        String model = aiModel.getModel();
        sendModel.setModel(model);
        if (StringUtil.isEmpty(baseUrl) || StringUtil.isEmpty(credential) || StringUtil.isEmpty(model)) {
            throw new DataException(MsgCode.SYS185.get());
        }
        AiReceiveModel receiveModel = null;
        try {
            String json = aiHttp(baseUrl, sendModel, credential);
            receiveModel = JsonUtil.getJsonToBean(json, AiReceiveModel.class);
        } catch (Exception e) {
            e.getStackTrace();
        }
        if (receiveModel == null) {
            throw new DataException(MsgCode.SYS187.get());
        }

        if (CollUtil.isEmpty(receiveModel.getChoices())) {
            throw new DataException(MsgCode.SYS187.get());
        }
        List<String> list = new ArrayList<>();
        for (Choice choice : receiveModel.getChoices()) {
            if (choice.getMessage() != null && choice.getMessage().getContent() != null) {
                list.add(choice.getMessage().getContent());
            }
        }

        return String.join("", list);
    }

    public static List<AiFormModel> generatorModelVO(String prompt, AiModel aiModel) {
        if (aiModel == null) {
            throw new DataException(MsgCode.SYS180.get());
        }
        String baseUrl = aiModel.getBaseUrl();
        String credential = aiModel.getCredential();
        String model = aiModel.getModel();
        if (StringUtil.isEmpty(baseUrl) || StringUtil.isEmpty(credential) || StringUtil.isEmpty(model)) {
            throw new DataException(MsgCode.SYS185.get());
        }
        List<Message> messageList = new ArrayList<>();
        Message sysMessage = new Message();
        sysMessage.setRole(SYSTEM);
        sysMessage.setContent(GEN_MODEL_QUETION);
        messageList.add(sysMessage);

        String userTemplate = "当前业务需求是:";
        Message userMessage = new Message();
        userMessage.setRole(USER);
        userMessage.setContent(userTemplate + prompt);
        messageList.add(userMessage);

        AiSendModel sendModel = new AiSendModel();
        sendModel.setModel(model);
        sendModel.setMessages(messageList);

        List<AiFormModel> list = new ArrayList<>();

        String json = aiHttp(baseUrl, sendModel, credential);
        AiReceiveModel receiveModel = JsonUtil.getJsonToBean(json, AiReceiveModel.class);
        if (CollUtil.isEmpty(receiveModel.getChoices())) {
            throw new DataException(MsgCode.SYS187.get());
        }
        try {
            String result = receiveModel.getChoices().get(0).getMessage().getContent();
            int startIndex = result.indexOf("[");
            int endIndex = result.lastIndexOf("]");
            if (startIndex != -1 && endIndex != -1 && startIndex < endIndex) {
                result = result.substring(startIndex, endIndex + 1).trim();
            }
            list = JsonUtil.getJsonToList(result, AiFormModel.class);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return list;
    }

    public static List<AiFlowModel> getFlowXml(String prompt, AiModel aiModel) {
        if (aiModel == null) {
            throw new DataException(MsgCode.SYS180.get());
        }
        String baseUrl = aiModel.getBaseUrl();
        String credential = aiModel.getCredential();
        String model = aiModel.getModel();
        if (StringUtil.isEmpty(baseUrl) || StringUtil.isEmpty(credential) || StringUtil.isEmpty(model)) {
            throw new DataException(MsgCode.SYS185.get());
        }
        List<Message> messageList = new ArrayList<>();
        Message sysMessage = new Message();
        sysMessage.setRole(SYSTEM);
        sysMessage.setContent(GEN_FLOW_QUETION);
        messageList.add(sysMessage);

        String userTemplate = "当前业务需求是:" + prompt;
        Message userMessage = new Message();
        userMessage.setRole(USER);
        userMessage.setContent(userTemplate);
        messageList.add(userMessage);


        AiSendModel sendModel = new AiSendModel();
        sendModel.setModel(model);
        sendModel.setMessages(messageList);

        List<AiFlowModel> list = new ArrayList<>();
        String json = aiHttp(baseUrl, sendModel, credential);
        AiReceiveModel receiveModel = JsonUtil.getJsonToBean(json, AiReceiveModel.class);
        if (CollUtil.isEmpty(receiveModel.getChoices())) {
            throw new DataException(MsgCode.SYS187.get());
        }
        try {
            String result = receiveModel.getChoices().get(0).getMessage().getContent();
            int startIndex = result.indexOf("[");
            int endIndex = result.lastIndexOf("]");
            if (startIndex != -1 && endIndex != -1 && startIndex < endIndex) {
                result = result.substring(startIndex, endIndex + 1).trim();
            }
            list = JsonUtil.getJsonToList(result, AiFlowModel.class);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return list;
    }

    private static String aiHttp(String baseUrl, AiSendModel body, String credential) {
        HttpRequest request = HttpRequest.of(baseUrl).method(Method.POST);
        request.body(JsonUtil.getObjectToString(body));
        String key = "Bearer " + credential;

        request.header("Authorization", key);
        request.setConnectionTimeout(5000);
        request.setReadTimeout(60000);
        try {
            return request.execute().body();
        } catch (Exception e) {
            throw new DataException(MsgCode.SYS187.get());
        }
    }

}
