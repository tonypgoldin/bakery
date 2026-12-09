package com.cakefactory.web.ui.pages;

import org.htmlunit.html.*;

import java.io.IOException;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class HomePage extends BasePage {
    public HomePage(HtmlPage page) {
        super(page);
    }

    private HtmlDivision selectItemBySKU(String sku) {
        HtmlElement element = page.getHtmlElementById(sku);
        return (HtmlDivision) element;
    }

    public List<String> getPastries() {
        final List<HtmlAnchor> anchors = page.getAnchors();
        return anchors.stream().map(DomNode::asNormalizedText).toList();
    }

    public void addItemToBasket(String sku) {
        HtmlDivision div = selectItemBySKU(sku);
        HtmlButton button = (HtmlButton) div.getByXPath(
                "following-sibling::button"
        ).get(0);

        assertThat(button.getAttribute("id")).isEqualTo("add_to_basket_btn");

        try {
            button.click();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public HtmlElement basketHeader() {
        return page.getHtmlElementById("basket");
    }
}
