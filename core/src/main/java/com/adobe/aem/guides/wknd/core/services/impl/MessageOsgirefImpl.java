package com.adobe.aem.guides.wknd.core.services.impl;

import com.adobe.aem.guides.wknd.core.services.MessageOsgiref;
import org.osgi.service.component.annotations.Component;

@Component(service = MessageOsgiref.class, immediate = true)
public class MessageOsgirefImpl implements MessageOsgiref {
    @Override
    public String messageRefService(String s) {
        return "Ganesh" + s;
    }
}
