package com.entityassist.website;

import com.jwebmp.core.base.angular.client.annotations.angular.NgApp;
import com.jwebmp.core.base.angular.services.NGApplication;
import com.jwebmp.core.base.angular.client.annotations.typescript.TsDependency;
import com.jwebmp.plugins.fontawesome5pro.FontAwesome5ProPageConfigurator;
import com.jwebmp.core.base.html.Script;
import com.jwebmp.webawesome.components.WebAwesomePageConfigurator;

@TsDependency(value = "ngx-markdown", version = "^22.1.1", overrides = true)
@NgApp(value = "ea-website", bootComponent = WebsiteBoot.class)
public class WebsiteApplication extends NGApplication<WebsiteApplication> {
    public WebsiteApplication() {
        WebAwesomePageConfigurator.setWaKitCode("6ea54e8336d3409b");
        // Keep the default Web Awesome theme and site palette when the kit adds its preset.
        getHead().add(new Script<>().addAttribute("type", "module").setText("""
                document.documentElement.classList.remove('wa-theme-active', 'wa-brand-pink', 'wa-palette-rudimentary');
                document.getElementById('wa-custom-style')?.remove();
                """));
        getOptions().setTitle("Entity Assist | Fluent Reactive Persistence for Java");
        FontAwesome5ProPageConfigurator.setKitCode("");
    }
}
