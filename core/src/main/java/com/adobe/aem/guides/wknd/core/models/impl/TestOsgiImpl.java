package com.adobe.aem.guides.wknd.core.models.impl;

import com.adobe.aem.guides.wknd.core.models.TestOsgi;
import com.adobe.aem.guides.wknd.core.services.TestOsgiService;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;

@Model(adaptables = {SlingHttpServletRequest.class, Resource.class},
adapters = {TestOsgi.class})
public class TestOsgiImpl implements TestOsgi {

    @OSGiService
    private TestOsgiService service;

    @Override
    public int getConfigId() {
        return service != null ? service.getConfigId() : -1;
    }

    @Override
    public String getConfigText() {
        return service != null ? service.getConfigText() : "service is null";
    }

    @Override
    public String getMessageRefConcat() {
        return service != null ? service.readMessageConcat() : "service is null";
    }
}
