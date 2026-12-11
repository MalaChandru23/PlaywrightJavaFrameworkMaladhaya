package scenarios;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.BeforeMethod;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class BaseTest {

    Playwright playwright;
    Browser browser;
    Page page;
    String baseurl;

    @BeforeMethod
    public void setUp() throws IOException {
        Properties prop =new Properties();
        FileInputStream fis =new FileInputStream("src/main/resources/config.properties");
        prop.load(fis);
        playwright = Playwright.create();
        String browserName =prop.getProperty("browser");
        if("firefox".equals(browserName)) {
            browser= playwright.firefox().launch();
        }
            else if ("safari".equals(browserName)) {
            browser = playwright.webkit().launch();

            } else {
                //browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            browser =playwright.chromium().launch();
            }


        page= browser.newPage();
        page.setDefaultTimeout(8000);
        baseurl = prop.getProperty("base_url");
        page.navigate(baseurl);
    }
}
