package jnpf.model.generater;

import lombok.Data;

import java.io.Serializable;

@Data
public class GenerLabelModel implements Serializable {
    /**
     * 字段
     */
    private String prop;
    /**
     * 列名
     */
    private String label;
}
