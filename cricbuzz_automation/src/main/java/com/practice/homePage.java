package com.practice;

import com.microsoft.playwright.Page;

public class homePage{
    private Page page;

    private String series="//a[text()='Series']";

    public homePage(Page page) {
        this.page=page;
    }
    public void clickOnSeries() {
        page.waitForSelector(series);
        page.click(series);
    }
    public String getTitleOfPage() {
        return page.title();
    }
    
}

