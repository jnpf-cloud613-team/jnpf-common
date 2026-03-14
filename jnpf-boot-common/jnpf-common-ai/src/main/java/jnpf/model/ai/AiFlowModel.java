package jnpf.model.ai;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class AiFlowModel {

    /**
     * id
     */
    private String id;

    /**
     * 编码
     */
    private String enCode;

    /**
     * 类型
     */
    private String type;

    /**
     * 编码
     */
    private String name;

    /**
     * 下个节点
     */
    private List<String> nextId;


}
