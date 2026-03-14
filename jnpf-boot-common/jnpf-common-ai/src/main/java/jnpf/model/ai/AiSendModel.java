package jnpf.model.ai;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class AiSendModel {

    /**
     * @see
     */
    private String model;

    /**
     * 设置seed参数会使文本生成过程更具有确定性，通常用于使模型每次运行的结果一致。
     * 在每次模型调用时传入相同的seed值（由您指定），并保持其他参数不变，模型将很可能返回相同的结果。
     */
    private Integer seed = 1234;

    /**
     * 允许模型生成的最大Token数。
     */
    private Integer maxTokens = 1500;

    /**
     * 核采样的概率阈值，用于控制模型生成文本的多样性。
     * top_p越高，生成的文本更多样。反之，生成的文本更确定。
     * 由于temperature与top_p均可以控制生成文本的多样性，因此建议您只设置其中一个值。
     */
    private Double topP = 0.8;

    /**
     * 采样温度，用于控制模型生成文本的多样性。
     * temperature越高，生成的文本更多样，反之，生成的文本更确定。
     * 由于temperature与top_p均可以控制生成文本的多样性，因此建议您只设置其中一个值。
     */
    private Double temperature = 0.85;

    /**
     * 内容
     */
    private List<Message> messages = new ArrayList<>();

}
