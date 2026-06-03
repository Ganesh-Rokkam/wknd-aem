package com.adobe.aem.guides.wknd.core.services.impl;

import com.adobe.aem.guides.wknd.core.config.TestOsgiconfig;
import com.adobe.aem.guides.wknd.core.services.MessageOsgiref;
import com.adobe.aem.guides.wknd.core.services.TestOsgiService;
import org.osgi.service.component.annotations.*;
import org.osgi.service.metatype.annotations.Designate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = TestOsgiService.class, immediate = true)
@Designate(ocd = TestOsgiconfig.class)
public class TestOsgiServiceImpl implements TestOsgiService {

    private int configId;
    private String configText;
    private static final Logger log = LoggerFactory.getLogger(TestOsgiServiceImpl.class);

    @Reference
    private MessageOsgiref messageOsgiref;

    @Activate
    protected void activateConfig(TestOsgiconfig config){
        this.configId = config.configId();
        this.configText = config.configText();
        log.info("TestOsgiService activated with configId={} and configText={}", configId, configText);
    }

    @Modified
    protected void modified(TestOsgiconfig config) {
        this.configId = config.configId();
        this.configText = config.configText();
        log.info("TestOsgiService modified with configId={} and configText={}", configId, configText);
    }

    @Deactivate
    protected void deactivate() {
        log.info("Deactivated TestOsgiService");
    }

    @Override
    public int getConfigId() {
        log.info("getConfigId called");
        return configId;
    }

    @Override
    public String getConfigText() {
        log.info("getConfigText called");
        return configText;
    }

    @Override
    public String readMessageConcat(){
        return messageOsgiref.messageRefService(configText);
    }

}
