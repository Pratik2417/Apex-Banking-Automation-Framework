package com.banking.framework.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoanManagementPages {
    private WebDriver driver;
    
    // Locators
    private By userField = By.id("username");
    private By passField = By.id("password");
    private By loginBtn = By.id("login-btn");
    private By customerName = By.name("custName");
    private By requestedAmt = By.name("loanAmount");
    private By applyBtn = By.id("apply-btn");
    private By panField = By.id("pan-number");
    private By verifyKycBtn = By.id("verify-kyc");
    private By creditScoreField = By.id("fetched-score");
    private By approveBtn = By.id("approve-loan");
    private By disburseBtn = By.id("disburse-funds");
    private By txnId = By.id("transaction-reference");

    public LoanManagementPages(WebDriver driver) { this.driver = driver; }

    public void login(String user, String pass) {
        driver.findElement(userField).sendKeys(user);
        driver.findElement(passField).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
    public void submitLoanApplication(String name, String amount) {
        driver.findElement(customerName).sendKeys(name);
        driver.findElement(requestedAmt).sendKeys(amount);
        driver.findElement(applyBtn).click();
    }
    public void performKycAndCreditCheck(String pan) {
        driver.findElement(panField).sendKeys(pan);
        driver.findElement(verifyKycBtn).click();
    }
    public void processApprovalAndDisbursement() {
        driver.findElement(approveBtn).click();
        driver.findElement(disburseBtn).click();
    }
    public String getTransactionId() {
        return driver.findElement(txnId).getText();
    }
}
