package pages;

import org.openqa.selenium.By;

public class OverviewPage extends BasePage{
    private final By finishBtn = By.id("finish");
    public void finish(){
        click(finishBtn);
    }
}
