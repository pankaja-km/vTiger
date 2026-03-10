package ObjectRepositoryPOM;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganisationPage {

	@FindBy(xpath="//img[@title='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(name="accountname")
	private WebElement Orgname;
	
	@FindBy(id="email1")
	private WebElement emailtbx;
	
	
    @FindBy(name="industry")
	private WebElement industrydropdown;
    
    @FindBy(name="bill_street")
    private WebElement billingaddress;
    


    @FindBy(name="bill_city")
    private WebElement billingcity;
    
    @FindBy(id="bill_state")
    private WebElement billingstate;
    
    @FindBy(name="bill_country")
    private WebElement billingCountry;
    
    @FindBy(name="ship_city")
    private WebElement shippingcity;
    
    @FindBy(name="ship_state")
    private WebElement shippingstate;
    
    @FindBy(name="ship_country")
    private WebElement shippingcountry;
   
    @FindBy(name="description")
    private WebElement descriptiontbx;
   
    @FindBy(name="button")
    private WebElement savebutton;
    
    @FindBy(xpath="//input[@value='  Cancel  ']")
    private WebElement cancelbutton;
    
    
    
    
                                         
                                         
    
    
    
    
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public OrganisationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	
	
	
	
	
	public WebElement getOrgname() {
		return Orgname;
	}






	public WebElement getEmailtbx() {
		return emailtbx;
	}






	public WebElement getIndustrydropdown() {
		return industrydropdown;
	}






	public WebElement getBillingaddress() {
		return billingaddress;
	}






	public WebElement getBillingcity() {
		return billingcity;
	}






	public WebElement getBillingstate() {
		return billingstate;
	}






	public WebElement getBillingCountry() {
		return billingCountry;
	}






	public WebElement getShippingcity() {
		return shippingcity;
	}






	public WebElement getShippingstate() {
		return shippingstate;
	}






	public WebElement getShippingcountry() {
		return shippingcountry;
	}






	public WebElement getDescriptiontbx() {
		return descriptiontbx;
	}






	public WebElement getSavebutton() {
		return savebutton;
	}






	public WebElement getCancelbutton() {
		return cancelbutton;
	}






	public WebElement getPlusicon() {
		return plusicon;
	}
	
	
	
}
