package Assessment;

import java.time.Duration;
import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class Q3_TestNG {

    WebDriver driver;

    @BeforeClass
    public void setup() {
        System.setProperty("webdriver.chrome.driver",
                "C:\\Users\\gaura\\Selenium_Project\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.goibibo.com/");
        
       
    }

    @Test
    public void flightBookingTest() {

        enterSource("New York");
        enterDestination("London");
        selectDepartureDate("2023-12-01");
        selectReturnDate("2023-12-15");

        clickSearch();

        int totalFlights = getFlightCount();
        Assert.assertTrue(totalFlights > 0, "No flights found!");

        int randomIndex = generateRandomIndex(totalFlights);
        System.out.println("Random Flight Index: " + randomIndex);

        selectFlight(randomIndex);

        String price = getFlightPrice(randomIndex);
        System.out.println("Selected Flight Price: " + price);

        fillPassengerDetails("John", "Doe", "john.doe@example.com", "1234567890");

        String totalPrice = getTotalPrice();
        System.out.println("Total Price: " + totalPrice);

        Assert.assertEquals(totalPrice, price, "Price mismatch!");

        enterPaymentDetails();
        confirmBooking();
    }

    public void enterSource(String city) {
        WebElement source = driver.findElement(By.xpath("//input[@placeholder='From']"));
        source.clear();
        source.sendKeys(city);
    }

    public void enterDestination(String city) {
        WebElement dest = driver.findElement(By.xpath("//input[@placeholder='To']"));
        dest.clear();
        dest.sendKeys(city);
    }

    public void selectDepartureDate(String date) {
        WebElement dept = driver.findElement(By.xpath("//input[@placeholder='Departure']"));
        dept.sendKeys(date);
    }

    public void selectReturnDate(String date) {
        WebElement ret = driver.findElement(By.xpath("//input[@placeholder='Return']"));
        ret.sendKeys(date);
    }

    public void clickSearch() {
        driver.findElement(By.xpath("//button[contains(text(),'Search')]")).click();
    }

    public int getFlightCount() {
        List<WebElement> flights = driver.findElements(By.xpath("//div[contains(@class,'flight')]"));
        int count = flights.size();
        System.out.println("Total Flights: " + count);
        return count;
    }

    public int generateRandomIndex(int count) {
        Random rand = new Random();
        return rand.nextInt(count);
    }

    public void selectFlight(int index) {
        List<WebElement> flights = driver.findElements(By.xpath("//button[contains(text(),'Select')]"));
        flights.get(index).click();
    }

    public String getFlightPrice(int index) {
        List<WebElement> prices = driver.findElements(By.xpath("//span[contains(@class,'price')]"));
        return prices.get(index).getText();
    }

    public void fillPassengerDetails(String fname, String lname, String email, String phone) {
        driver.findElement(By.id("firstName")).sendKeys(fname);
        driver.findElement(By.id("lastName")).sendKeys(lname);
        driver.findElement(By.id("email")).sendKeys(email);
        driver.findElement(By.id("phone")).sendKeys(phone);

        driver.findElement(By.xpath("//button[contains(text(),'Continue')]")).click();
    }

    public String getTotalPrice() {
        WebElement total = driver.findElement(By.xpath("//span[@id='totalPrice']"));
        return total.getText();
    }

    public void enterPaymentDetails() {
        driver.findElement(By.id("cardNumber")).sendKeys("1111222233334444");
        driver.findElement(By.id("cardName")).sendKeys("John Doe");
        driver.findElement(By.id("expiry")).sendKeys("12/25");
        driver.findElement(By.id("cvv")).sendKeys("123");
    }

    public void confirmBooking() {
        driver.findElement(By.xpath("//button[contains(text(),'Book')]")).click();

        String confirmation = driver.findElement(By.id("confirmation")).getText();
        System.out.println("Booking Confirmed: " + confirmation);

        Assert.assertNotNull(confirmation);
    }

    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}