package com.adobe.aem.guides.wknd.core.config;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name = "WKND Game API Configuration")
public @interface GamesApiConfiguration {

    @AttributeDefinition(name = "Games API Base URL")
    String apiBaseUrl() default "http://localhost:8080";
}
