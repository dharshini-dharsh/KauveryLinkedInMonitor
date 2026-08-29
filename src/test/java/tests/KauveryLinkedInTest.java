package tests;

import base.BaseTest;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LinkedInPage;

public class KauveryLinkedInTest extends BaseTest {

    private LinkedInPage linkedInPage;

    @BeforeMethod
    public void start() {

        setup();

        linkedInPage = new LinkedInPage(driver);
    }

    @Test
    public void kauveryHospitalMonitoring() {

        System.out.println();
        System.out.println("=================================");
        System.out.println("KAUVERY LINKEDIN MONITOR");
        System.out.println("=================================");

        // 1. Verify existing LinkedIn session
        linkedInPage.verifyLoggedIn();

        // 2. Search company
        linkedInPage.searchKauveryHospital();

        // 3. Open correct company result
        linkedInPage.openKauveryHospitalCompany();

        // 4. Follow company
        linkedInPage.followKauveryHospital();

        // 5. Print final page details
        linkedInPage.printPageDetails();

        System.out.println();
        System.out.println("=================================");
        System.out.println("TEST COMPLETED");
        System.out.println("=================================");
    }

    @AfterMethod
    public void close() {

        tearDown();
    }
}