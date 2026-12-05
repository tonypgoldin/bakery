package com.cakefactory.web.ui;

import com.cakefactory.web.ui.pages.HomePage;
import org.htmlunit.WebClient;
import org.htmlunit.html.HtmlPage;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class HomePageTest {
    private static final String BASE_URL = "http://localhost:8080";

    @Test
    public void givenPastries_whenOnHomePage_thenPastriesAreVisible() throws Exception {
        try (WebClient webClient = WebClientFactory.getWebClient()) {
            final HtmlPage page = webClient.getPage(BASE_URL);

            final HomePage homePage = new HomePage(page);

            final List<String> actual = homePage.getPastries();

            assertThat(actual).contains("All Butter Croissant", "Chocolate Croissant", "Red Velvet",
                    "Victoria Sponge", "Carrot Cake");
        }
    }
}
