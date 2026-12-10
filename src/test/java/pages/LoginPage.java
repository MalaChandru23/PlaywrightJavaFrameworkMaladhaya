package pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {

    Page  page;
    String baseurl;
    private static final String email_placeholder ="you@email.com";
    private static final  String password_label="Password";


    public LoginPage(Page page,String baseurl) {
        this.page =page;
        this.baseurl =baseurl;
    }

    public DashboardPage login() {

        page.navigate(baseurl);
        System.out.println(page.title());


        //to check whether the page has the title:
        assertThat(page).hasTitle("EventHub — Discover & Book Events");

        //To login:
        //page.getByLabel("Email").fill("malachandru16@gmail.com");
        page.getByPlaceholder(email_placeholder).fill("malachandru16@gmail.com");
        page.getByLabel(password_label).fill("D@ddylove23");
        page.getByRole(AriaRole.BUTTON,new Page.GetByRoleOptions().setName("Sign In")).click();
        DashboardPage eventcheck =new DashboardPage(page);
        eventcheck.waitForEventsToLoad();
        return eventcheck;

    }
}
