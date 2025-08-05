package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.github.javafaker.Faker;

import base.TestBase;

public class TestUtils extends TestBase {
	
	public static final Duration PAGE_LOAD_TIMEOUT = Duration.ofSeconds(30);
	public static final Duration IMPLICIT_WAIT = Duration.ofSeconds(30);
	public static final Duration EXPLICIT_WAIT = Duration.ofSeconds(30);
	public static String TESTDATA_SHEET_PATH = " write path of excel sheet";
	
	public TestUtils()
	{
		PageFactory.initElements(driver,this);
	}
	
	// It is used for dynamic user login

	public static void logindetails(String username, String passward){
		driver.findElement(By.cssSelector("a[href='/users/sign_in']")).click();
		driver.findElement(By.id("user_email")).sendKeys(username);
		driver.findElement(By.id("password_field")).sendKeys(passward);
		driver.findElement(By.cssSelector("button[name='button']")).click();
		
		//Thread.sleep(2000);
	}
	public static String RandomNameGenerator() {
		Faker faker = new Faker();
		String random_name = faker.name().fullName();
		return random_name;
	}
	public static String RandomWebsiteGenerator() {
		Faker faker = new Faker();
		String random_website = "https://www." + faker.internet().domainName();
		return random_website;
	}
	public static String RandomMobileNumberGenerator() {
		Faker faker = new Faker();
		String random_number = faker.phoneNumber().cellPhone();
		return random_number;
	}
	public static String RandomEmailGenerator() {
		Faker faker = new Faker();
		String random_email = faker.internet().emailAddress();
		return random_email;
	}
	public static String RandomStreet() {
		Faker faker = new Faker(Locale.US);
		String random_street = faker.address().streetAddress();
		return random_street;
	}
	public static String RandomCity() {
		Faker faker = new Faker(Locale.US);
		String random_city = faker.address().city();
		return random_city;
	}
	public static String RandomState() {
		Faker faker = new Faker(Locale.US);
		String random_state = faker.address().state();
		return random_state;
	}
	public static String RandomZipcode() {
		Faker faker = new Faker(Locale.US);
		String random_zipcode = faker.address().zipCode();
		return random_zipcode;
	}
	public static String RandomCountry() {
		Faker faker = new Faker();
		String random_country = faker.address().country();
		return random_country;
	}
	// It is used for 1st level menu navigation

	public static void navigate_to_option1(WebElement menu, WebElement submenu) throws InterruptedException {
		Actions action = new Actions(driver);
		action.moveToElement(menu).click().perform();
		Thread.sleep(3000);
		action.moveToElement(submenu).click().perform();
		Thread.sleep(2000);
	}
	
	/*public static ArrayList<String> getData(String testCaseName) throws IOException {
		String filePath = prop.getProperty("ExlSheet");
        ArrayList<String> rowData = new ArrayList<>();

        FileInputStream fis = new FileInputStream(filePath);
        XSSFWorkbook workbook = new XSSFWorkbook(fis);

        int sheetCount = workbook.getNumberOfSheets();

        for (int i = 0; i < sheetCount; i++) {
            if (workbook.getSheetName(i).equalsIgnoreCase("Add Lenders")) {
                Sheet sheet = workbook.getSheetAt(i);

                Iterator<Row> rowIterator = sheet.iterator();
                Row headerRow = rowIterator.next();

                // Identify the 'Add Lenders' column index
                int testCaseColumnIndex = -1;
                int colIndex = 0;
                for (Cell cell : headerRow) {
                    if (cell.getStringCellValue().equalsIgnoreCase("Testcases")) {
                        testCaseColumnIndex = colIndex;
                        break;
                    }
                    colIndex++;
                }

                if (testCaseColumnIndex == -1) {
                    throw new RuntimeException("Testcases column not found in sheet: Testdata");
                }

                // Scan rows to find the matching test case name
                while (rowIterator.hasNext()) {
                    Row row = rowIterator.next();
                    Cell testCaseCell = row.getCell(testCaseColumnIndex);
                    if (testCaseCell != null && testCaseCell.getStringCellValue().equalsIgnoreCase(testCaseName)) {
                        // Extract full row
                        for (Cell cell : row) {
                            switch (cell.getCellType()) {
                                case STRING:
                                    rowData.add(cell.getStringCellValue());
                                    break;
                                case NUMERIC:
                                    rowData.add(NumberToTextConverter.toText(cell.getNumericCellValue()));
                                    break;
                                case BOOLEAN:
                                    rowData.add(String.valueOf(cell.getBooleanCellValue()));
                                    break;
                                case FORMULA:
                                    rowData.add(cell.getCellFormula()); // or evaluate
                                    break;
                                default:
                                    rowData.add("");
                            }
                        }
                        break; // Stop after finding the row
                    }
                }
            }
        }

        workbook.close();
        fis.close();
        return rowData;
    } */

	
	public static Object[][] getTestData(String sheetName) {
		System.out.println("Sheet name is: " + sheetName);
		
	        String filePath = prop.getProperty("ExlSheet");
	        System.out.println("File path is: " + filePath);
	        Object[][] data = null;
	        try {
	            FileInputStream fis = new FileInputStream(filePath);	            
	            Workbook workbook = WorkbookFactory.create(fis);
	            Sheet sheet = workbook.getSheet(sheetName);
	            int rows = sheet.getLastRowNum();
	            int cols = sheet.getRow(0).getLastCellNum();

	            data = new Object[rows][1];

	            for (int i = 1; i <= rows; i++) {
	                for (int j = 0; j < cols; j++) {
	                    data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
	                }
	            }
	            workbook.close();
	            fis.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        return data;
	    }
	}



