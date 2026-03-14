package jnpf.base;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
public class UserOrgPosModel implements Serializable {
    private List<KeyNameModel> organizeList;
    private List<KeyNameModel> positionList;
    private List<KeyNameModel> groupList;
    private List<KeyNameModel> roleList;
}
