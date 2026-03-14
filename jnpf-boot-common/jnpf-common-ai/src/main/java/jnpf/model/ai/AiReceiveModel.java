package jnpf.model.ai;

import lombok.Data;

import java.util.List;


@Data
public class AiReceiveModel {
    private String id;
    private String object;
    private long created;
    private String model;
    private List<Choice> choices;
    private Usage usage;
    private String warning;
    private String systemFingerprint;
}
