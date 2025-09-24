package WebDriverMethods;



import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ManageMethod {
	public static void main(String[] args) {
		//Launching The Browser
		WebDriver driver=new ChromeDriver();
		//maximize The Window
		 driver.manage().window().maximize();
		//Navigate To An Application
		driver.get("https://www.jiomart.com/");
		//Minimize The Window
		//driver.manage().window().minimize();
		//Full Screen The Window
		//driver.manage().window().fullscreen();
		//Fetching The Size Of The Window
		Dimension dim= driver.manage().window().getSize();
		System.out.println("Dimension:"+dim);
		//Fetching The Width And Height
		System.out.println("width:"+dim.getWidth());
		System.out.println("height:"+dim.getHeight());
		//Get Position Of The Window
		Point p=driver.manage().window().getPosition();
		System.out.println(p);
		System.out.println("xAxis:"+p.getX());
		System.out.println("yAxis:"+p.getY());
		Dimension d=new Dimension(200, 700);
		driver.manage().window().setSize(d);
		System.out.println(d);
		Point q=new Point(20, 800);
		driver.manage().window().setPosition(q);
		System.out.println(q);
	}

}
