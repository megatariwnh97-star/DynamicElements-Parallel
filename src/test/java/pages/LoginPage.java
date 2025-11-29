package pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage{
    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginButton = By.id("login-button");

    public void setLoginButton(String user, String pass){
        driver.findElement(username).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        click(loginButton);
    }
}
