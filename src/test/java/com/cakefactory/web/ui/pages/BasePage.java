package com.cakefactory.web.ui.pages;

import org.htmlunit.html.HtmlElement;
import org.htmlunit.html.HtmlPage;

public abstract class BasePage {
    protected HtmlPage page;

    protected BasePage(HtmlPage page) {
        this.page = page;
    }

    public HtmlElement getElement(String id) {
        return page.getHtmlElementById(id);
    }

    public String getElementText(String id) {
        HtmlElement element = page.getHtmlElementById(id);

        return element.asNormalizedText();
    }

    public Integer getStatusCode() {
        return page.getWebResponse().getStatusCode();
    }
}
