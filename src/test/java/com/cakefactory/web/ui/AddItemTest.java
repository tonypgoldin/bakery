package com.cakefactory.web.ui;

import com.cakefactory.web.ui.pages.HomePage;
import org.htmlunit.WebClient;
import org.htmlunit.html.HtmlElement;
import org.htmlunit.html.HtmlPage;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class AddItemTest {
    private static final String BASE_URL = "http://localhost:8080";

    @Test
    public void givenAUser_whenTheUserWantsToAddItemsTOBasket_thenItemsAreAddedToBasket() throws Exception {
        try (WebClient webClient = WebClientFactory.getWebClient()) {
            final HtmlPage page = webClient.getPage(BASE_URL);

            final HomePage homePage = new HomePage(page);

            homePage.addItemToBasket("PASTRY_102");

            HtmlElement actual = homePage.basketHeader();

            assertThat(actual.asNormalizedText()).contains("Basket: 1 item(s)");
        }
    }
}
