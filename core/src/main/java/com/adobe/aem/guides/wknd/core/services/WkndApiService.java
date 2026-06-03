package com.adobe.aem.guides.wknd.core.services;

public interface WkndApiService {

    String getApiUrl();

    String getApiKey();

    boolean isFeatureEnabled();
}