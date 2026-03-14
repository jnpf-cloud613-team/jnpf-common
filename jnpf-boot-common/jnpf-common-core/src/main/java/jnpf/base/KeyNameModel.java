package jnpf.base;

import lombok.Data;

import java.io.Serializable;

@Data
public class KeyNameModel implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String fullName;
    private String treeName;
    private String treeId;
    private String icon;
}
