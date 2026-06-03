package com.adobe.aem.guides.wknd.core.services.impl;

import com.adobe.aem.guides.wknd.core.config.WkndApiConfig;
import com.adobe.aem.guides.wknd.core.services.WkndApiService;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.metatype.annotations.Designate;

@Component(service = WkndApiService.class, immediate = true)
@Designate(ocd = WkndApiConfig.class)
public class WkndApiServiceImpl implements WkndApiService {

    private String apiUrl;
    private String apiKey;
    private boolean featureEnabled;

    @Activate
    protected void activate(WkndApiConfig config) {
        this.apiUrl = config.apiUrl();
        this.apiKey = config.apiKey();
        this.featureEnabled = config.featureEnabled();
    }

    @Override
    public String getApiUrl() {
        return apiUrl;
    }

    @Override
    public String getApiKey() {
        return apiKey;
    }

    @Override
    public boolean isFeatureEnabled() {
        return featureEnabled;
    }
}