package jnpf.model.visualjson;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TableFields {
    private String field;
    private String aliasName;
    private String fieldName;
    private String dataType;
    private Integer primaryKey;

    public TableFields(String field, String fieldName) {
        this.field = field;
        this.fieldName = fieldName;
    }
}
