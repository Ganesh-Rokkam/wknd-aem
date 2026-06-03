package com.adobe.aem.guides.wknd.core.services;

public interface SimpleJobService {

    void triggerJob(String message);

    void triggerGameJob(long brandId);

    String getLastJobMessage();

    void setLastJobMessage(String message);
}