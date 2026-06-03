package com.adobe.aem.guides.wknd.core.services.impl;

import com.adobe.aem.guides.wknd.core.config.GamesApiConfiguration;
import com.adobe.aem.guides.wknd.core.services.GamesApiConfigService;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = GamesApiConfigService.class, immediate = true)
@Designate(ocd = GamesApiConfiguration.class)
public class GamesApiConfigServiceImpl implements GamesApiConfigService {

    private static final Logger LOG = LoggerFactory.getLogger(GamesApiConfigServiceImpl.class);

    private String apiBaseUrl;

    @Activate
    protected void activate(GamesApiConfiguration config) {
        this.apiBaseUrl = config.apiBaseUrl();
        LOG.error("Testing the log file");
        LOG.info("Games API Base URL configured as: {}", apiBaseUrl);
    }

    @Override
    public String getApiBaseUrl() {
        return apiBaseUrl;
    }
}