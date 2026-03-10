package ObjectRepositoryPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG']")
	private WebElement profileElement;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signoutlink;
	
	@FindBy(linkText = "Calendar")
	private WebElement calendarLink;
	
	@FindBy(linkText = "Leads")
	private WebElement LeadsLink;
	
	@FindBy(linkText = "Organizations")
	private WebElement OrganizationsLink;
	
	@FindBy(linkText = "Contacts")
	private WebElement ContactsLink;
	
	@FindBy(linkText = "Opportunities")
	private WebElement OpportunitiesLink;
	
	@FindBy(linkText = "Products")
	private WebElement ProductsLink;
	
	@FindBy(linkText = "Documents")
	private WebElement DocumentsLink;
	
	@FindBy(linkText = "Email")
	private WebElement EmailLink;
	
	@FindBy(linkText = "Trouble Tickets")
	private WebElement TroubleTicketsLink;
	
	@FindBy(linkText = "Dashboard")
	private WebElement DashboardLink;
	
	@FindBy(linkText = "More")
	private WebElement MoreLink;
	
	
	
	
	
	//initiazation
	
   public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
   
   //utilization

	public WebElement getProfileElement() {
		return profileElement;
	}

	public WebElement getSignoutlink() {
		return signoutlink;
	}

	public WebElement getCalendarLink() {
		return calendarLink;
	}

	public WebElement getLeadsLink() {
		return LeadsLink;
	}

	public WebElement getOrganizationsLink() {
		return OrganizationsLink;
	}

	public WebElement getContactsLink() {
		return ContactsLink;
	}

	public WebElement getOpportunitiesLink() {
		return OpportunitiesLink;
	}

	public WebElement getProductsLink() {
		return ProductsLink;
	}

	public WebElement getDocumentsLink() {
		return DocumentsLink;
	}

	public WebElement getEmailLink() {
		return EmailLink;
	}

	public WebElement getTroubleTicketsLink() {
		return TroubleTicketsLink;
	}

	public WebElement getDashboardLink() {
		return DashboardLink;
	}

	public WebElement getMoreLink() {
		return MoreLink;
	}
	
	

	
	
}
