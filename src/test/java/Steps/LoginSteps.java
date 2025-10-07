package Steps;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import pages.Dashboard_hamburger_menu;
import pages.UserLoginPage;
import pages.hamburger_menu_Options.Inventory;

import java.awt.*;


public class LoginSteps {

    UserLoginPage userLogin = new UserLoginPage();
    Dashboard_hamburger_menu menu = new Dashboard_hamburger_menu();
    Inventory inventory = new Inventory();

    @Given("the app is launched")
    public void the_app_is_launched() {

        // handled by hooks (before scenario) in Appium driver init
        System.out.println("App is launched successfully.");
    }

    @Then("the login screen should be visible")
    public void the_login_screen_should_be_visible() {
        userLogin.checkLoginScreen();
    }


    @Given("^I enter invalid login credentials and verify the error message$")
    public void i_enter_invalid_login_credentials_and_verify_the_error_message() throws Throwable {
        userLogin.InvalidLoginCredential_Jason();
    }


    @Given("I enter valid login credentials and verify ticket list page")
    public void i_enter_valid_login_credentials_and_verify_ticket_list_page() {
        userLogin.LoginCredential_Json();
    }

    @Given("I verify user is redirected to the ticket list page")
    public void i_verify_user_is_redirected_to_the_ticket_list_page() {
        userLogin.ticketListPageRedirection();
    }

    @Given("I check dashboard menu icon and verify menu view")
    public void i_check_dashboard_menu_icon_and_verify_menu_view() throws InterruptedException {
        menu.dashBoardMenu();
        menu.printMenuElements();

    }


}
