package com.cakefactory.web.ui;

import org.htmlunit.BrowserVersion;
import org.htmlunit.WebClient;

public final class WebClientFactory {
    public static WebClient getWebClient() {
        WebClient client = new WebClient(BrowserVersion.CHROME);
        client.getOptions().setJavaScriptEnabled(true);
        client.getOptions().setCssEnabled(true);
        client.getOptions().setThrowExceptionOnScriptError(true);
        client.getOptions().setTimeout(10000);

        return client;
    }

    private WebClientFactory() {}
}
