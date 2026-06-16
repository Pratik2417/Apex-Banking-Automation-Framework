package com.banking.tests.ui;
import com.banking.framework.base.BaseTest;
import com.banking.framework.pages.LoanManagementPages;
import com.banking.framework.utilities.DatabaseUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoanWorkflowTest extends BaseTest {
    @Test
    public void testEndToEndLoanLifecycle() {
        LoanManagementPages bankingApp = new LoanManagementPages(driver);
        
        bankingApp.login("loan_officer_1", "SecurePass123");
        bankingApp.submitLoanApplication("Rajesh Kumar", "750000");
        bankingApp.performKycAndCreditCheck("ABCDE1234F");
        bankingApp.processApprovalAndDisbursement();
        
        String referenceId = bankingApp.getTransactionId();
        Assert.assertNotNull(referenceId, "Transaction ID generation failed.");
        
        // Assert backend state mutation in system via mock DB engine
        String dbStatus = DatabaseUtils.executeQueryAndGetStatus("SELECT status FROM lms_loans WHERE txn_id='" + referenceId + "'");
        Assert.assertEquals(dbStatus, "DISBURSED", "Database transaction state sync mismatch.");
    }
}
