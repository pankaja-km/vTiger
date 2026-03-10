package ObjectRepositoryPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.decorators.WebDriverDecorator;

public class LoginPage {
	
	//declaration
	
	@FindBy(name="user_name")
	private WebElement untbx;
	
	@FindBy(name="user_password")
	private WebElement pstbx;
	
	@FindBy(id="submitButton")
	private WebElement lgbtn;
	
	
	//initialization 
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	

	// utilization getters and setters -> go to source -> generate getter and setters -> select getters button -> generate button


	public WebElement getUntbx() {
		return untbx;
	}


	public WebElement getPstbx() {
		return pstbx;
	}


	public WebElement getLgbtn() {
		return lgbtn;
	}
	
	
	
	

}
