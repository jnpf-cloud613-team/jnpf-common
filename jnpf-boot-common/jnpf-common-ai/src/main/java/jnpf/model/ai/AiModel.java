package jnpf.model.ai;

import lombok.Data;

@Data
public class AiModel {
    /**
     * 名称
     */
    private String fullName;

    /**
     * 模型
     */
    private String model;

    /**
     * 路径
     */
    private String baseUrl;

    /**
     * 凭证
     */
    private String credential;
}
