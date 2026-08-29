package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.WaitUtils;

import java.time.Duration;
import java.util.List;

public class LinkedInPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    public LinkedInPage(WebDriver driver) {

        this.driver = driver;
        this.wait = new WaitUtils(driver);
    }

    // =========================================================
    // SEARCH BOX
    // Multiple locators because LinkedIn UI can vary
    // =========================================================

    private final By searchBoxes = By.cssSelector(
            "input[placeholder*='Search'], " +
                    "input[aria-label*='Search'], " +
                    "input[data-test-global-search-input]"
    );

    // =========================================================
    // COMPANY RESULT
    // =========================================================

    private final By kauveryLinks = By.xpath(
            "//a[contains(.,'Kauvery Hospital')]"
    );

    // =========================================================
    // FOLLOW
    // =========================================================

    private final By followButtons = By.xpath(
            "//button[" +
                    "normalize-space()='Follow' " +
                    "or contains(@aria-label,'Follow')" +
                    "]"
    );

    // =========================================================
    // CHECK LOGIN
    // =========================================================

    public void verifyLoggedIn() {

        String currentUrl = driver.getCurrentUrl();

        System.out.println(
                "Checking LinkedIn login..."
        );

        if (currentUrl.contains("/login")) {

            throw new RuntimeException(
                    "LinkedIn is not logged in. " +
                            "Login manually in the debugging Chrome first."
            );
        }

        if (currentUrl.contains("/authwall")) {

            throw new RuntimeException(
                    "LinkedIn Authwall detected. " +
                            "The current browser session is not authenticated."
            );
        }

        System.out.println(
                "LinkedIn session appears active."
        );
    }

    // =========================================================
    // FIND SEARCH BOX
    // =========================================================

    private WebElement getSearchBox() {

        try {

            return wait.clickable(searchBoxes);

        } catch (Exception e) {

            System.out.println(
                    "Primary search locator not found."
            );

            // Fallback: inspect all visible input elements
            List<WebElement> inputs =
                    driver.findElements(By.tagName("input"));

            for (WebElement input : inputs) {

                try {

                    if (input.isDisplayed()) {

                        String placeholder =
                                input.getAttribute("placeholder");

                        String aria =
                                input.getAttribute("aria-label");

                        if ((placeholder != null &&
                                placeholder.toLowerCase()
                                        .contains("search"))
                                ||
                                (aria != null &&
                                        aria.toLowerCase()
                                                .contains("search"))) {

                            return input;
                        }
                    }

                } catch (Exception ignored) {
                }
            }

            throw new RuntimeException(
                    "LinkedIn Search box could not be located."
            );
        }
    }

    // =========================================================
    // SEARCH KAUVERY HOSPITAL
    // =========================================================

    public void searchKauveryHospital() {

        System.out.println();
        System.out.println(
                "Searching for Kauvery Hospital..."
        );

        WebElement search = getSearchBox();

        search.click();

        search.sendKeys(Keys.CONTROL, "a");

        search.sendKeys("Kauvery Hospital");

        search.sendKeys(Keys.ENTER);

        // Wait until LinkedIn leaves homepage
        WebDriverWait explicitWait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(20)
                );

        explicitWait.until(
                ExpectedConditions.urlContains("/search")
        );

        System.out.println(
                "Search results page opened."
        );

        System.out.println(
                "Current URL: " + driver.getCurrentUrl()
        );
    }

    // =========================================================
    // OPEN KAUVERY HOSPITAL COMPANY
    // =========================================================

    public void openKauveryHospitalCompany() {

        System.out.println();
        System.out.println(
                "Looking for Kauvery Hospital company result..."
        );

        WebDriverWait explicitWait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(20)
                );

        List<WebElement> results =
                explicitWait.until(
                        ExpectedConditions
                                .visibilityOfAllElementsLocatedBy(
                                        kauveryLinks
                                )
                );

        for (WebElement result : results) {

            try {

                String text = result.getText();

                if (text != null &&
                        text.toLowerCase()
                                .contains("kauvery hospital")) {

                    System.out.println(
                            "Company result found: " + text
                    );

                    result.click();

                    System.out.println(
                            "Kauvery Hospital company result clicked."
                    );

                    return;
                }

            } catch (Exception ignored) {
            }
        }

        throw new RuntimeException(
                "Kauvery Hospital company result not found."
        );
    }

    // =========================================================
    // FOLLOW COMPANY
    // =========================================================

    public void followKauveryHospital() {

        System.out.println();
        System.out.println(
                "Checking Follow button..."
        );

        try {

            WebElement follow =
                    wait.clickable(followButtons);

            String buttonText =
                    follow.getText().trim();

            System.out.println(
                    "Detected button: " + buttonText
            );

            if (buttonText.equalsIgnoreCase("Follow")) {

                follow.click();

                System.out.println(
                        "Follow button clicked successfully."
                );

            } else {

                System.out.println(
                        "Company may already be followed."
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "Follow button was not found."
            );

            System.out.println(
                    "Possible reason: already following the company."
            );
        }
    }

    // =========================================================
    // PRINT DETAILS
    // =========================================================

    public void printPageDetails() {

        System.out.println();
        System.out.println(
                "========== CURRENT PAGE =========="
        );

        System.out.println(
                "Title: " + driver.getTitle()
        );

        System.out.println(
                "URL: " + driver.getCurrentUrl()
        );

        System.out.println(
                "=================================="
        );
    }
}