// package com.practice;

// import org.testng.annotations.Test;
// import java.nio.file.Paths;

// public class cricbuzzSeriesTest extends base {
    
//     @Test
//     public void validateSeriesPage(){
//         homePage hp=new homePage(page);
//         hp.clickOnSeries();
        
//         AusTour at=new AusTour(page);
        
//         at.clickOnAusTour();

//         page.screenshot(new com.microsoft.playwright.Page.ScreenshotOptions().setPath(Paths.get("C:\\Users\\HP\\Desktop\\automation\\cricbuzz_automation\\src\\Resources\\seriesPage.png")));


//     }
    
// }

// package com.practice;

// import org.testng.annotations.Listeners;
// import org.testng.annotations.Test;

// import io.qameta.allure.Description;

// import java.nio.file.Paths;

// @Listeners({io.qameta.allure.testng.AllureTestNg.class})
// public class cricbuzzSeriesTest extends base {


//     @Test
//     @Description("Validate India tour of Australia series page")
//     public void validateSeriesPage() {
//         homePage hp = new homePage(page);
//         hp.clickOnSeries();

//         AusTour at = new AusTour(page);
//         at.clickOnAusTour();

//         // Add timestamp to screenshot filename
//         String screenshotPath = String.format(
//             "C:\\Users\\HP\\Desktop\\automation\\cricbuzz_automation\\src\\Resources\\seriesPage_%d.png",
//             System.currentTimeMillis()
//         );
//         page.screenshot(
//             new com.microsoft.playwright.Page.ScreenshotOptions().setPath(Paths.get(screenshotPath))
//         );
//     }
// }

package com.practice;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Attachment;

import java.nio.file.Paths;
import java.nio.file.Files;

@Listeners({io.qameta.allure.testng.AllureTestNg.class})
public class cricbuzzSeriesTest extends base {

    @Test
    @Description("Validate India tour of Australia series page")
    public void validateSeriesPage() {
        homePage hp = new homePage(page);
        hp.clickOnSeries();

        AusTour at = new AusTour(page);
        at.clickOnAusTour();

        // Take screenshot with timestamp
        String screenshotPath = String.format(
            "C:\\Users\\HP\\Desktop\\automation\\cricbuzz_automation\\src\\Resources\\seriesPage_%d.png",
            System.currentTimeMillis()
        );
        page.screenshot(
            new com.microsoft.playwright.Page.ScreenshotOptions().setPath(Paths.get(screenshotPath))
        );

        // Attach screenshot to Allure report
        attachScreenshotToAllure(screenshotPath);
    }

    @Attachment(value = "Series Page Screenshot", type = "image/png")
    public byte[] attachScreenshotToAllure(String path) {
        try {
            return Files.readAllBytes(Paths.get(path));
        } catch (Exception e) {
            e.printStackTrace();
            return new byte[0];
        }
    }
}
