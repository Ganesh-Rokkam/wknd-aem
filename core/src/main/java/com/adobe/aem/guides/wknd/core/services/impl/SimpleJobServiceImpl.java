package com.adobe.aem.guides.wknd.core.services.impl;

import com.adobe.aem.guides.wknd.core.services.SimpleJobService;
import org.apache.sling.event.jobs.JobManager;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import java.util.HashMap;
import java.util.Map;

@Component(service = SimpleJobService.class, immediate = true)
public class SimpleJobServiceImpl implements SimpleJobService {

    public static final String JOB_TOPIC = "wknd/simple/job";
    public static final String GAME_JOB_TOPIC = "wknd/game/job";

    private volatile String lastJobMessage = "No job processed yet";

    @Reference
    private JobManager jobManager;

    @Override
    public void triggerJob(String message) {
        Map<String, Object> jobProperties = new HashMap<>();
        jobProperties.put("message", message);

        jobManager.addJob(JOB_TOPIC, jobProperties);
    }

    @Override
    public void triggerGameJob(long brandId) {
        Map<String, Object> jobProperties = new HashMap<>();
        jobProperties.put("brandId", brandId);

        jobManager.addJob(GAME_JOB_TOPIC, jobProperties);
    }

    @Override
    public String getLastJobMessage() {
        return lastJobMessage;
    }

    @Override
    public void setLastJobMessage(String lastJobMessage) {
        this.lastJobMessage = lastJobMessage;
    }
}