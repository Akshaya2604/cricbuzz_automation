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

package com.practice;

import org.testng.annotations.Test;
import java.nio.file.Paths;

public class cricbuzzSeriesTest extends base {

    @Test
    public void validateSeriesPage() {
        homePage hp = new homePage(page);
        hp.clickOnSeries();

        AusTour at = new AusTour(page);
        at.clickOnAusTour();

        // Add timestamp to screenshot filename
        String screenshotPath = String.format(
            "C:\\Users\\HP\\Desktop\\automation\\cricbuzz_automation\\src\\Resources\\seriesPage_%d.png",
            System.currentTimeMillis()
        );
        page.screenshot(
            new com.microsoft.playwright.Page.ScreenshotOptions().setPath(Paths.get(screenshotPath))
        );
    }
}