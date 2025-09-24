package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class WriteBackUpDataToPropertyFile {

	public static void main(String[] args) throws IOException {
		//Convert Physical File To Java Object
		FileInputStream fis=new FileInputStream("./src/test/resources/data.properties");
		//Create An Object Of Properties
		Properties p=new Properties();
		//Load Properties Object
		p.load(fis);
		//Enter The Data To Properties Object
		p.put("subject", "Selenium");
		//Convert Properties Object To Physical File
		FileOutputStream fos=new FileOutputStream("./src/test/resources/data.properties");
		//Save The Property File
		p.store(fos, "Updated");

	}

}
