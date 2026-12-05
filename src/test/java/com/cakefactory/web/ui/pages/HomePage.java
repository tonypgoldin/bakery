package com.cakefactory.web.ui.pages;

import org.htmlunit.html.DomNode;
import org.htmlunit.html.HtmlAnchor;
import org.htmlunit.html.HtmlPage;

import java.util.List;

public class HomePage extends BasePage {
    public HomePage(HtmlPage page) {
        super(page);
    }

    public List<String> getPastries() {
        final List<HtmlAnchor> anchors = page.getAnchors();
        return anchors.stream().map(DomNode::asNormalizedText).toList();
    }
}
