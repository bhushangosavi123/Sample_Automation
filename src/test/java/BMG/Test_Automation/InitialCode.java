package BMG.Test_Automation;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.poi.sl.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Test_Components.Base_Test_1;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class InitialCode extends Base_Test_1 {

	@Test(dataProvider = "getdatafromexcel")
	public void Initialtest(HashMap<String, String> input) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup(); // Auto-resolves ChromeDriver
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
		driver.findElement(By.id("userEmail")).sendKeys(input.get("email"));
		driver.findElement(By.id("userPassword")).sendKeys(input.get("Pass"));
		driver.findElement(By.id("login")).click();

		List<WebElement> Prod = driver.findElements(By.cssSelector(".mb-3"));
		// System.out.println(Prod.get(0));

		WebElement p = Prod.stream()
				.filter(s -> s.findElement(By.cssSelector("b")).getText().equalsIgnoreCase("ZARA COAT 3")).findFirst()
				.orElse(null);

		p.findElement(By.cssSelector(".w-10")).click();

		// Or

		// Using same in For loop

		/*
		 * for(int i=0;i<Prod.size();i++) {
		 * 
		 * WebElement a = Prod.get(i);
		 * 
		 * 
		 * String Actual = a.findElement(By.cssSelector("b")).getText();
		 * 
		 * 
		 * System.out.println(Actual);
		 * 
		 * if(Actual.equalsIgnoreCase("ZARA COAT 3")) {
		 * a.findElement(By.cssSelector(".w-10")).click(); break; }
		 * 
		 * }
		 * 
		 */

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ng-animating")));
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".toast-container")));

		System.out.println(driver.findElement(By.cssSelector(".toast-container")).getText());

		wait.until(ExpectedConditions
				.visibilityOf(driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']"))));

		Thread.sleep(2000);
		driver.findElement(By.cssSelector("button[routerlink='/dashboard/cart']")).click();

	}

	@DataProvider
	public Object[][] getdata() throws IOException {

		List<HashMap<String, String>> data = getjsondata();
		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}

	@DataProvider
	public Object[][] getdatafromexcel() throws IOException {

		String path = "C:\\Users\\bhushgos\\eclipse-workspace\\Test_Automation\\src\\main\\java\\Data\\Testdata.xlsx";

		List<HashMap<String, String>> data = getExcelData(path, "Sheet1");

		//return data.stream().map(e -> new Object[] { e }).toArray(Object[][]::new);

		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}

}
