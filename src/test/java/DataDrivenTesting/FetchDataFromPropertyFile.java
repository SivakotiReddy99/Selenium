package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FetchDataFromPropertyFile {

	public static void main(String[] args) throws IOException {
		//Step-01:Convert Physical File To Java Obj
		FileInputStream fis=new FileInputStream("./src/test/resources/data.properties");
		//Step-02: Create An Object Of Properties
		Properties prop= new Properties();
		//Step-03: Load The Data From Java Object To Property Object
		prop.load(fis);
		//Step-4:Fetch The Data From Property Object Using Key
		String data=prop.getProperty("url");
		String data1=prop.getProperty("browser");
		String data2=prop.getProperty("username");
		String data3=prop.getProperty("password");
		String data4=prop.getProperty("timeouts");
		System.out.println(data);
		System.out.println(data1);
		System.out.println(data2);
		System.out.println(data3);
		System.out.println(data4);
		
	}

}
