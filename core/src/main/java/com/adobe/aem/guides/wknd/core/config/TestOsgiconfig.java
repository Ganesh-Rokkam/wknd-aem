package com.adobe.aem.guides.wknd.core.config;

import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;

@ObjectClassDefinition(name="Sample OSGI configuration",
description = "Just a sample")
public @interface TestOsgiconfig {

    @AttributeDefinition(name = "config ID",
    description = "Enter a random number",
    type = AttributeType.INTEGER)
    int configId();

    @AttributeDefinition(name = "config name",
            description = "Enter a random text",
            type = AttributeType.STRING)
    String configText() default "This is just a random default string";

}
