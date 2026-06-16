package com.banking.tests.api;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class BankingApiTest {
    @BeforeClass
    public void setupBaseUri() {
        RestAssured.baseURI = "https://api.banking-los-mock.com/v1";
    }
    @Test
    public void testCreditBureauIntegrationAPI() {
        given()
            .header("Content-Type", "application/json")
            .body("{\"pan\":\"ABCDE1234F\", \"income\":75000}")
        .when()
            .post("/credit-bureau/score")
        .then()
            .statusCode(200)
            .body("creditScore", greaterThanOrEqualTo(650))
            .body("eligibilityStatus", equalTo("ELIGIBLE"));
    }
    @Test
    public void testPaymentGatewayDisbursementAPI() {
        given()
            .header("Authorization", "Bearer settlement-token-9982")
            .body("{\"account\":\"910020030405\",\"amount\":750000,\"gateway\":\"RAZORPAY\"}")
        .when()
            .post("/payments/disburse")
        .then()
            .statusCode(200)
            .body("transactionStatus", equalTo("SUCCESS"));
    }
}
