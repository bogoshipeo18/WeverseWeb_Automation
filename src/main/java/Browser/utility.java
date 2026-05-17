package Browser;

import java.io.FileReader;
import java.util.Properties;

public class utility {

	//READS DATA FROM THE PROPERTIES FILE
	public static String properties(String data) throws Exception {  
		String propertiesData = null;
		try {
			String filePath = System.getProperty("user.dir") +
					"\\src\\main\\resources\\Configure.properties";
			FileReader reader = new FileReader(filePath);
			Properties p = new Properties();
			p.load(reader);
			propertiesData = p.getProperty(data);   
		} catch (Exception e) {
			System.out.println("Properties : " + e);
		}
		return propertiesData;   
	}
	
	//TEMPORARY MAIN METHOD TO READ PROPERTIES FILE
	/*public static void main(String[] args) throws Exception {
		System.out.println(utility.properties("url"));	
	}*/
}
