package jnpf.model.visualjson.analysis;

import jnpf.model.visualjson.TableModel;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Data
public class TableModels {
	private List<TableModel> table = new ArrayList<>();
	private List<Map<String,Object>> jsonArray = new ArrayList<>();
}
