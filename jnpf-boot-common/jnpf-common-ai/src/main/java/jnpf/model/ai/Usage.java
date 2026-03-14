package jnpf.model.ai;

import lombok.Data;

@Data
public class Usage {
    private long promptTokens;
    private long completionTokens;
    private long totalTokens;
}
