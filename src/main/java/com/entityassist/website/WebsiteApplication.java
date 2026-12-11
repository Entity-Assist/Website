package com.entityassist.website;

import com.jwebmp.core.base.angular.client.annotations.angular.NgApp;
import com.jwebmp.core.base.angular.services.NGApplication;
import com.jwebmp.core.base.html.Link;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.plugins.fontawesome5pro.FontAwesome5ProPageConfigurator;
import com.jwebmp.webawesome.components.WebAwesomePageConfigurator;

@TsDependency(value = "ngx-markdown", version = "^22.1.1", overrides = true)
@NgApp(value = "ea-website", bootComponent = WebsiteBoot.class)
public class WebsiteApplication extends NGApplication<WebsiteApplication> {
    public WebsiteApplication() {
        WebAwesomePageConfigurator.setBasePath("/webawesome/");
        addAttribute("data-webawesome", "/webawesome/");
        getHead().add(new Link<>()
                .setTag("link")
                .addAttribute("rel", "stylesheet")
                .addAttribute("href", "/webawesome/styles/webawesome.css"));
        getOptions().setTitle("Entity Assist | Fluent Reactive Persistence for Java");
        FontAwesome5ProPageConfigurator.setKitCode("");
    }
}
