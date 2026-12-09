package com.cakefactory.web.ui;

import com.cakefactory.web.ui.pages.HomePage;
import org.htmlunit.HttpMethod;
import org.htmlunit.WebClient;
import org.htmlunit.WebRequest;
import org.htmlunit.html.HtmlElement;
import org.htmlunit.html.HtmlPage;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.net.URL;
import java.util.List;

import static org.apache.http.HttpStatus.SC_CREATED;
import static org.assertj.core.api.Assertions.assertThat;

class AddItemTest {
    private static HomePage homePage(WebClient webClient) throws IOException {
        final HtmlPage page = webClient.getPage(BASE_URL);

        return new HomePage(page);
    }

    private static HomePage addItem(WebClient webClient, String sku) throws IOException {
        WebRequest request = new WebRequest(new URL(String.format("%s/basket/%s", BASE_URL, sku)), HttpMethod.POST);

        HtmlPage updatedPage = webClient.getPage(request);

        return new HomePage(updatedPage);
    }

    private static final String BASE_URL = "http://localhost:8080";

    @Test
    void givenAUser_whenTheUserWantsToAddItemsTOBasket_thenItemsAreAddedToBasket() throws Exception {
        try (WebClient webClient = WebClientFactory.getWebClient()) {
            webClient.getOptions().setCssEnabled(false);
            webClient.getOptions().setJavaScriptEnabled(false);

            final HomePage homePage = homePage(webClient);

            HtmlElement actual = homePage.basketHeader();

            assertThat(actual.asNormalizedText()).contains("Basket: 0 item(s)");

            final HomePage updatedHomePage = addItem(webClient, "PASTRY_102");

            actual = updatedHomePage.basketHeader();
            assertThat(updatedHomePage.getStatusCode()).isEqualTo(SC_CREATED);

            assertThat(actual.asNormalizedText()).contains("Basket: 1 item(s)");

            final List<String> pastries = homePage.getPastries();

            assertThat(pastries).contains("All Butter Croissant", "Chocolate Croissant", "Red Velvet",
                    "Victoria Sponge", "Carrot Cake");

        }
    }
}
