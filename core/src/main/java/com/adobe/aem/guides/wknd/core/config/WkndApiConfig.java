package com.adobe.aem.guides.wknd.core.config;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(
        name = "WKND API Configuration",
        description = "OSGi configuration for WKND service"
)
public @interface WkndApiConfig {

    @AttributeDefinition(
            name = "API URL",
            description = "Base URL for external API"
    )
    String apiUrl() default "https://example.com/api";

    @AttributeDefinition(
            name = "API Key",
            description = "API key for external API"
    )
    String apiKey() default "";

    @AttributeDefinition(
            name = "Feature Enabled",
            description = "Enable or disable feature"
    )
    boolean featureEnabled() default false;
}