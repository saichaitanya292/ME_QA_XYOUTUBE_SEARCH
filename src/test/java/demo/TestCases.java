package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row; 
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.time.Duration;
import java.util.List;
import java.util.logging.Level;

import demo.utils.ExcelDataProvider;
import demo.wrappers.Wrappers;

public class TestCases extends ExcelDataProvider{ 
        ChromeDriver driver;

        /*
         * TODO: Write your tests here with testng @Test annotation.
         * Follow `testCase01` `testCase02`... format or what is provided in
         * instructions
         */
         @Test
         public void testCase01() {

                // Go to YouTube.com and Assert you are on the correct URL
                driver.get("https://www.youtube.com/");
                String currentUrl = driver.getCurrentUrl();
                SoftAssert softAssert = new SoftAssert();
                softAssert.assertEquals(currentUrl, "https://www.youtube.com/", "Incorrect URL");

                // Click on "About" at the bottom of the sidebar
                // Scroll the left pane to bring the "About" link into view
                WebElement leftPane = driver.findElement(By.id("guide"));
                JavascriptExecutor js = (JavascriptExecutor) driver;
                js.executeScript("arguments[0].scrollIntoView();", leftPane);
                WebElement aboutLink = driver.findElement(By.xpath("//*[@href='https://www.youtube.com/about/']"));
                aboutLink.click();

                // Print the message on the screen
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement messageElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='ytabout__content']")));  
                String message = messageElement.getText();
                System.out.println("Message: " + message);
         }

        @Test
        public void testCase02() throws InterruptedException {

                // Go to YouTube.com and Assert you are on the correct URL
                driver.get("https://www.youtube.com/");

                // Go to the "Films" or "Movies" tab
                // Wait for the "Films" or "Movies" tab to be visible
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
                WebElement filmsTab = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@href='/feed/storefront?bp=ogUCKAU%3D']")));
                filmsTab.click();
               

                WebElement rightArrow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@aria-label='Next']")));
                rightArrow.click();
                rightArrow.click();
                Thread.sleep(30000);
                
               

                // Apply a Soft Assert on whether the movie is marked "A" for Mature or not
                // Wait for the movie maturity badge to load
                WebElement movieMaturity = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"items\"]/ytd-grid-movie-renderer[12]/ytd-badge-supported-renderer/div[2]/p")));
                String maturity = movieMaturity.getText();
                SoftAssert softAssert = new SoftAssert();
                softAssert.assertEquals(maturity, "A", "Movie is not marked as 'A' for Mature");

                // Apply a Soft assert on the movie category to check if it exists
                WebElement movieCategory = driver.findElement(By.xpath("//*[@id='items']/ytd-grid-movie-renderer[16]/a/span"));
                String category = movieCategory.getText();
                System.out.println(category);
                String[] splitText = category.split(" • ");
                String movieGenre = splitText[0];
                String movieYear = splitText[1];
                System.out.println("Movie Genre: " + movieGenre);
                System.out.println("Movie Year: " + movieYear);
                softAssert.assertTrue(movieGenre.equals("Comedy") || movieGenre.equals("Animation") || movieGenre.equals("Drama"), "Movie category does not match expected values");

                softAssert.assertAll();
                }

                @Test
                public void testCase03() throws InterruptedException {

                        // Go to YouTube.com and Assert you are on the correct URL
                        driver.get("https://www.youtube.com/");

                        // Go to the "Music" tab
                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
                        WebElement musicTab = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@href='/channel/UC-9-kyTW8ZkZNDHQJ6FgpwQ']")));
                        musicTab.click();

                        // Wait for the 1st section to load

                        WebElement firstSection = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@title=\"India's Biggest Hits\"]")));

                        // Scroll to the extreme right in the 1st section
                        WebElement rightArrow = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@aria-label='Next'])[1]")));
                        rightArrow.click();
                        Thread.sleep(30000);

                        // Print the name of the playlist
                        WebElement playlistName = driver.findElement(By.xpath("(//*[@href='/playlist?list=RDCLAK5uy_kjNBBWqyQ_Cy14B0P4xrcKgd39CRjXXKk&playnext=1&index=1'])[2]"));
                        String name = playlistName.getText();
                        System.out.println("Playlist Name: " + name);

                        // Soft Assert on the number of tracks listed
                        WebElement trackList = driver.findElement(By.xpath("(//*[@class='badge-shape-wiz__text'])[6]"));
                        String tracks = trackList.getText();
                        int numTracks = Integer.parseInt(tracks.split(" ")[0]);
                        SoftAssert softAssert = new SoftAssert();
                        softAssert.assertTrue(numTracks <= 50, "Number of tracks listed is greater than 50");

                        softAssert.assertAll();
                }


                
                @Test
                public void testCase04() throws InterruptedException {

                        // Go to YouTube.com and Assert you are on the correct URL
                        driver.get("https://www.youtube.com/");

                        // Go to the "News" tab
                        // Go to the "News" tab
                        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
                        WebElement newsTab = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@href='/channel/UCYfdidRxbB8Qhf0Nx7ioOYw']")));
                        newsTab.click();
                       

                        // Wait for the "Latest News Posts" section to load
                        // WebElement latestNewsSection = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@title='Latest News Posts']")));

                        // Get the title and body of the 1st 3 "Latest News Posts"
                        for (int i = 1; i <= 3; i++) {
                        WebElement postTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='author-text']/span)[" + i + "]")));
                        WebElement postBody = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//*[@id='home-content-text']/span[1])[" + i + "]")));

                                String title = postTitle.getText();
                                String body = postBody.getText();

                                System.out.println("Post " + i + " Title: " + title);
                                System.out.println("Post " + i + " Body: " + body);
                        }

                        // Get the sum of the number of likes on all 3 posts
                        int totalLikes = 0;
                        for (int i = 1; i <= 3; i++) {
                                try {
                                        WebElement likesElement = driver.findElement(By.xpath(("(//*[@id='vote-count-middle'])["+ i + "]")));
                                        String likesText = likesElement.getText();
                                        int likes = Integer.parseInt(likesText);
                                        totalLikes += likes;
                                } catch (NoSuchElementException e) {
                                        // If no likes given, add 0 to the total
                                        totalLikes += 0;
                                }
                        }

                        System.out.println("Total Likes: " + totalLikes);
                }
                
                @Test
                public void testCase05() throws Exception {
                        // Read data from Excel file
                        String filePath = System.getProperty("user.dir") + "/src/test/resources/data.xlsx";
                        String sheetName = "Sheet1";
                        ExcelDataProvider excelDataProvider = new ExcelDataProvider();

                        // Use Apache POI to read data from Excel file
                        Workbook workbook = null;
                        FileInputStream file = null;
                                file = new FileInputStream(filePath);
                                workbook = new XSSFWorkbook(file);
                                Sheet sheet = workbook.getSheet(sheetName);

                                // Get the number of rows in the Excel sheet
                                int rowCount = sheet.getLastRowNum() - sheet.getFirstRowNum();

                                // Iterate through each row in the Excel sheet
                                for (int i = 1; i <= rowCount; i++) {
                                        // Get the search query from the Excel sheet
                                        Row row = sheet.getRow(i);
                                        String searchQuery = row.getCell(0).getStringCellValue();

                                        // Go to YouTube.com and search for the query
                                        driver.get("https://www.youtube.com/");
                                        WebElement searchBox = driver.findElement(By.name("search_query"));
                                        searchBox.sendKeys(searchQuery);
                                        searchBox.sendKeys(Keys.ENTER);
                                        // Scroll till the sum of each video's views reach 10,000
                                        int totalViews = 0;
                                        while (totalViews < 100000000) {
                                                // Get the current sum of views
                                                List<WebElement> viewElements = driver.findElements(By.xpath("//*[@id='metadata-line']"));
                                                int sum = 0;
                                                int k=1;
                                                for (WebElement viewElement : viewElements) {
                                                        String viewText = viewElement.getText();

                                                        String[] viewText_array = viewText.split(" ");
                                                        String viewcount = viewText_array[0];  
                                                        WebElement element = driver.findElement(By.xpath("(//div[@id='metadata-line'])["+ k +"]"));
                                                        JavascriptExecutor js = (JavascriptExecutor) driver;
                                                        js.executeScript("arguments[0].scrollIntoView();", element);
                                                        if (viewText.isEmpty()) {
                                                                        sum += 0;
                                                        } else {
                                                                        if (viewText.contains("K")) {
                                                                                        float views = Float.parseFloat(viewText.split("K")[0]) * 1000;
                                                                                        sum += views;
                                                                        } else if (viewText.contains("M")) {
                                                                                        float views = Float.parseFloat(viewText.split("M")[0]) * 1000000;
                                                                                        sum += views;
                                                                        } else if (viewText.contains("B")) {
                                                                                        float views = Float.parseFloat(viewText.split("B")[0]) * 1000000000;
                                                                                        sum += views;
                                                                        } else {
                                                                                        float views = Float.parseFloat(viewText.split(" ")[0]);
                                                                                        sum += views;
                                                                        }
                                                        }
                                                        k++;
                                                }
                                                totalViews = sum;

                                                // Scroll to the bottom of the page
                                                JavascriptExecutor js = (JavascriptExecutor) driver;
                                                js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
                                        }
                                        Thread.sleep(2000);
                                
                                        }

                                        // Rest of the code...
                          
                                            file.close();
                                
                                
                                                workbook.close();
                        
                                        }
                                
                

                                // Get the number of rows in the Excel sheet
                             

                                // Iterate through each row in the Excel sheet
                     


        
                // Write your code here
                // Use Wrappers class to interact

        /*
         * Do not change the provided methods unless necessary, they will help in
         * automation and assessment
         */
        @BeforeTest
        public void startBrowser() {
                System.setProperty("java.util.logging.config.file", "logging.properties");

                // NOT NEEDED FOR SELENIUM MANAGER
                // WebDriverManager.chromedriver().timeout(30).setup();

                ChromeOptions options = new ChromeOptions();
                LoggingPreferences logs = new LoggingPreferences();

                logs.enable(LogType.BROWSER, Level.ALL);
                logs.enable(LogType.DRIVER, Level.ALL);
                options.setCapability("goog:loggingPrefs", logs);
                options.addArguments("--remote-allow-origins=*");

                System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

                driver = new ChromeDriver(options);

                driver.manage().window().maximize();
        }

        @AfterTest
        public void endTest() {
                driver.close();
                driver.quit();

        }
}