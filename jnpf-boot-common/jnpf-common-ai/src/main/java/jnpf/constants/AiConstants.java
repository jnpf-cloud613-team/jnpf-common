package jnpf.constants;

/**
 * AI 常量
 *
 * @author JNPF开发平台组
 * @copyright 引迈信息技术有限公司
 * @date 2024/10/9 14:05
 */
public class AiConstants {

    private AiConstants(){}

    public static final String OPENAI_HOST = "https://dashscope.aliyuncs.com/compatible-mode/";

    public static final String CONFIGURATION_PREFIX = "spring.cloud.ai.openai";

    public static final String DEFAULT_HTTP_CLIENT_BEAN_NAME = "defaultOpenAiHttpClient";

    public static final String GEN_MODEL_COMPNENT = "- input - textarea - inputNumber - switch - radio - checkbox - select - datePicker - timePicker - uploadFile - uploadImg - colorPicker - rate - slider - editor - depSelect - posSelect - userSelect - roleSelect - areaSelect - signature - sign - location";

    public static final String GEN_MODEL_QUETION = "根据当前业务需求，设计相应的表单结构。请仅返回JSON数据，不包含其他任何形式的内容。预期结果是一个JSON数组，因涉及不同表单需求，故可能包含多个表单对象。请确保命名规避数据库与编程保留字。\n" +
            "所需表单应充分利用以下组件列表进行设计： " + GEN_MODEL_COMPNENT + "。\n" +
            "参考给定的JSON格式，属性包含：中文名（tableTitle)、英文名(tableName)、字段列表(fields)；字段列表是一个json数组，包含字段英文名(fieldName)、字段中文名(fieldTitle)等；" +
            "创建表单结构，示例如下： [ { \"tableTitle\": \"商城订单\", \"tableName\": \"online_order_form\", \"fields\": [ {\"fieldTitle\": \"订单编号\", \"fieldName\": \"order_id\", \"fieldDbType\": \"varchar\", \"fieldComponent\": \"input\"}, {\"fieldTitle\": \"订单状态\", \"fieldName\": \"order_status\", \"fieldDbType\": \"int\", \"fieldComponent\": \"radio\", \"fieldOptions\":[{\"id\":\"1\", \"fullName\":\"未付款\"},{\"id\":\"2\", \"fullName\":\"已付款\"}]}] }, { \"tableTitle\": \"订单商品明细\", \"tableName\": \"order_item_details\", \"fields\": [ {\"fieldTitle\": \"订单ID（外键）\", \"fieldName\": \"order_id_fk\", \"fieldDbType\": \"varchar\", \"fieldComponent\": \"input\"}, {\"fieldTitle\": \"商品名称\", \"fieldName\": \"product_name\", \"fieldDbType\": \"varchar\", \"fieldComponent\": \"input\"}, {\"fieldTitle\": \"商品数量\", \"fieldName\": \"quantity\", \"fieldDbType\": \"int\", \"fieldComponent\": \"inputNumber\"}] } ]\n" +
            "请依据实际业务逻辑，合理选择组件与字段类型，确保设计的表单既能满足数据收集需求，又便于用户操作。";

    public static final String GEN_FLOW_QUETION = "根据当前业务需求，设计相应的流程结构。请仅返回JSON数据,不包含其他任何形式的内容，预期结果是一个JSON数据。" +
            "参考给定的JSON格式，属性包含：流程（flowXml)、中文名（fullName)、英文名(enCode)；" +
            "创建流程结构，示例如下：{\"enCode\":\"leave\",\"fullName\":\"请假流程\",\"flowXml\":\"<?xml version=\\\"1.0\\\" encoding=\\\"UTF-8\\\"?><bpmn2:definitions xmlns:xsi=\\\"http://www.w3.org/2001/XMLSchema-instance\\\" xmlns:bpmn2=\\\"http://www.omg.org/spec/BPMN/20100524/MODEL\\\" xmlns:bpmndi=\\\"http://www.omg.org/spec/BPMN/20100524/DI\\\" xmlns:dc=\\\"http://www.omg.org/spec/DD/20100524/DC\\\" xmlns:di=\\\"http://www.omg.org/spec/DD/20100524/DI\\\" id=\\\"sample-diagram\\\" targetNamespace=\\\"http://www.flowable.org/processdef\\\" xsi:schemaLocation=\\\"http://www.omg.org/spec/BPMN/20100524/MODEL BPMN20.xsd\\\">\\n    <bpmn2:process id=\\\"Process_1\\\" isExecutable=\\\"true\\\">\\n        <bpmn2:startEvent id=\\\"Event_04q7xii\\\">\\n            <bpmn2:outgoing>Flow_026otk8</bpmn2:outgoing>\\n        </bpmn2:startEvent>\\n        <bpmn2:userTask id=\\\"Activity_0x7jbm1\\\">\\n            <bpmn2:incoming>Flow_026otk8</bpmn2:incoming>\\n            <bpmn2:outgoing>Flow_0hyov7e</bpmn2:outgoing>\\n        </bpmn2:userTask>\\n        <bpmn2:sequenceFlow id=\\\"Flow_026otk8\\\" sourceRef=\\\"Event_04q7xii\\\" targetRef=\\\"Activity_0x7jbm1\\\">\\n        </bpmn2:sequenceFlow>\\n        <bpmn2:endEvent id=\\\"Event_06nxded\\\">\\n            <bpmn2:incoming>Flow_0hyov7e</bpmn2:incoming>\\n        </bpmn2:endEvent>\\n        <bpmn2:sequenceFlow id=\\\"Flow_0hyov7e\\\" sourceRef=\\\"Activity_0x7jbm1\\\" targetRef=\\\"Event_06nxded\\\">\\n        </bpmn2:sequenceFlow>\\n    </bpmn2:process>\\n    <bpmndi:BPMNDiagram id=\\\"BPMNDiagram_1\\\">\\n        <bpmndi:BPMNPlane id=\\\"BPMNPlane_1\\\" bpmnElement=\\\"Process_1\\\">\\n            <bpmndi:BPMNShape id=\\\"Event_04q7xii_di\\\" bpmnElement=\\\"Event_04q7xii\\\">\\n                <dc:Bounds x=\\\"145\\\" y=\\\"304\\\" width=\\\"90\\\" height=\\\"32\\\"/>\\n            </bpmndi:BPMNShape>\\n            <bpmndi:BPMNShape id=\\\"Activity_0x7jbm1_di\\\" bpmnElement=\\\"Activity_0x7jbm1\\\">\\n                <dc:Bounds x=\\\"395\\\" y=\\\"276\\\" width=\\\"200\\\" height=\\\"88\\\"/>\\n            </bpmndi:BPMNShape>\\n            <bpmndi:BPMNShape id=\\\"Event_06nxded_di\\\" bpmnElement=\\\"Event_06nxded\\\">\\n                <dc:Bounds x=\\\"755\\\" y=\\\"304\\\" width=\\\"90\\\" height=\\\"32\\\"/>\\n            </bpmndi:BPMNShape>\\n            <bpmndi:BPMNEdge id=\\\"Flow_026otk8_di\\\" bpmnElement=\\\"Flow_026otk8\\\">\\n                <di:waypoint x=\\\"235\\\" y=\\\"320\\\"/>\\n                <di:waypoint x=\\\"395\\\" y=\\\"320\\\"/>\\n            </bpmndi:BPMNEdge>\\n            <bpmndi:BPMNEdge id=\\\"Flow_0hyov7e_di\\\" bpmnElement=\\\"Flow_0hyov7e\\\">\\n                <di:waypoint x=\\\"595\\\" y=\\\"320\\\"/>\\n                <di:waypoint x=\\\"755\\\" y=\\\"320\\\"/>\\n            </bpmndi:BPMNEdge>\\n        </bpmndi:BPMNPlane>\\n    </bpmndi:BPMNDiagram>\\n</bpmn2:definitions>\"}\n" +
            "请依据实际业务逻辑，合理选择组件与字段类型，确保设计的流程既能满足数据收集需求，又便于用户操作。";

    public static final String CHAT_PRE_QUETION = "引迈信息技术有限公司下的低代码产品JNPF介绍";



    /**
     * 模型名称
     * @see com.unfbx.chatgpt.entity.chat.ChatCompletion.Model
     * <a href="https://help.aliyun.com/zh/model-studio/getting-started/models">阿里官方稳定模型列表</a>
     */
    public static class Model{

        private Model(){}

        /**
         * 通义千问系列效果最好的模型，适合复杂、多步骤的任务。
         */
        public static final String QWEN_MAX = "qwen-max";
        /**
         * 通义千问系列速度最快、成本很低的模型，适合简单任务。
         */
        public static final String QWEN_TURBO = "qwen-turbo";
        /**
         * 通义千问开源版, 可部署参数最高的版本, 云版本收费
         */
        public static final String QWEN_25_72 = "qwen2.5-72b-instruct";
        /**
         * 通义千问开源版, 官方提供接口免费版本, 云版本限时免费
         */
        public static final String QWEN_25_3 = "qwen2.5-3b-instruct";

    }
}
