package jnpf.model;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 *
 *
 * @author JNPF开发平台组
 * @version V3.1.0
 * @copyright 引迈信息技术有限公司
 * @date 2021/3/15 9:18
 */
@Data
public class FlowWorkListVO {
    private List<FlowWorkModel> wait = new ArrayList<>();
    private List<FlowWorkModel> flowTask = new ArrayList<>();
    private List<FlowWorkModel> flow = new ArrayList<>();
    private List<FlowWorkModel> charge = new ArrayList<>();
    private List<FlowWorkModel> circulate = new ArrayList<>();
    private List<FlowWorkModel> permission = new ArrayList<>();
}
