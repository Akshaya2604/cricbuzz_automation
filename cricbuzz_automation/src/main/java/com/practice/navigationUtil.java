package com.practice;

import com.microsoft.playwright.Page;

public class navigationUtil {
    private Page page;

    public navigationUtil(Page page) {
        this.page = page;
    }

    public void goTo(String url) {
        page.navigate(url);
    }

    public String getPageTitle() {
        return page.title();
    }
}
