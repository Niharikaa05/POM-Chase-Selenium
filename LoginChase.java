package com.pages;




public class LoginChase {
	WebDriver driver;

	public LoginChase(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(xpath = "//input[@id='userId-text-input-field']")
	WebElement email;

	@FindBy(xpath = "//input[@id='password-text-input-field']")
	WebElement password;

	@FindBy(xpath = "//button[@id='signin-button']")
	WebElement loginbtn;

	public void login_Chase(String uname, String pass) {
		email.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();
	}
}