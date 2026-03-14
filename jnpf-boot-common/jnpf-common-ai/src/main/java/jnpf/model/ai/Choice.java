package jnpf.model.ai;

import lombok.Data;

@Data
public class Choice {
    private long index;
    private Message delta;
    private Message message;
    private String finishReason;
}
