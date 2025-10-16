package org.java;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Pogo extends Mthds {
public Pogo() {
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(id="twotabsearchtextbox")
private WebElement searchbox;
public WebElement getSearchbox() {
	return searchbox;
}

{
	
}
}
