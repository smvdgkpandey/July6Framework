package BasicUtility;

import java.io.FileNotFoundException;
import java.io.IOException;

public interface PropertyReader {
	
	public String readData(String path,String key) throws IOException;

}
