// package com.practice;

// import com.microsoft.playwright.Page;
// import java.nio.file.Paths;

// public class AusTour {
//     private Page page;

//     private String australiaTour="//div[text()='India tour of Australia, 2025']";

//     public AusTour(Page page) {
//         this.page=page;
//     }
//     public void clickOnAusTour() {
//         page.waitForSelector(australiaTour);
//         page.click(australiaTour);
//         page.waitForLoadState();
//         page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get("C:\\Users\\HP\\Desktop\\automation\\cricbuzz_automation\\src\\Resources\\austour.png")));
//     }

//     public void returnToHomePage() {
//         page.navigate("https://www.cricbuzz.com/");
//     }
    
// }
package com.practice;

import com.microsoft.playwright.Page;
import java.nio.file.Paths;

public class AusTour {
    private Page page;

    private String australiaTour = "//div[text()='India tour of Australia, 2025']";

    public AusTour(Page page) {
        this.page = page;
    }

    public void clickOnAusTour() {
        page.waitForSelector(australiaTour);
        page.click(australiaTour);
        page.waitForLoadState();

        // Add timestamp to screenshot filename
        String screenshotPath = String.format(
            "C:\\Users\\HP\\Desktop\\automation\\cricbuzz_automation\\src\\Resources\\austour_%d.png",
            System.currentTimeMillis()
        );
        page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(screenshotPath)));
    }

    public void returnToHomePage() {
        page.navigate("https://www.cricbuzz.com/");
    }
}