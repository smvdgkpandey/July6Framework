package BasicUtility;

import java.io.IOException;

public interface ExcelReader {
	public String readData(String path,String sheet,int row,int col) throws IOException;
}
