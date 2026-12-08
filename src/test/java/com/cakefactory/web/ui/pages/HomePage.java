package com.cakefactory.web.ui.pages;

import org.htmlunit.html.*;

import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class HomePage extends BasePage {
    public HomePage(HtmlPage page) {
        super(page);
    }

    private HtmlDivision selectItemBySKU(String sku) {
        HtmlElement element = page.getHtmlElementById(sku);
        return (HtmlDivision) element;
    }

    private void addItemToBasket(DomElement itemElement) {
        HtmlElement basketElement = page.getHtmlElementById("basket");

    }

    public List<String> getPastries() {
        final List<HtmlAnchor> anchors = page.getAnchors();
        return anchors.stream().map(DomNode::asNormalizedText).toList();
    }

    public void addItemToBasket(String sku) {
        HtmlDivision itemElement = selectItemBySKU(sku);
        Iterable<DomElement> iter = itemElement.getChildElements();

        Stream<DomElement> stream = StreamSupport.stream(iter.spliterator(), false);

        Optional<DomElement> found = stream.filter(s -> "add_to_basket_button".equals((s.getAttribute("id"))))
                .findFirst();

        found.ifPresent(element -> {
            try {
                element.click();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
    }

    public HtmlElement basketHeader() {
        return page.getHtmlElementById("basket");
    }
}
