package com.adobe.aem.guides.wknd.core.services.impl;


import com.adobe.aem.guides.wknd.core.models.Game;
import com.adobe.aem.guides.wknd.core.services.GamesApiService;
import com.adobe.aem.guides.wknd.core.services.SimpleSchedulerService;
import org.apache.sling.commons.scheduler.ScheduleOptions;
import org.apache.sling.commons.scheduler.Scheduler;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;
import java.util.List;

@Component(service = SimpleSchedulerService.class, immediate = true)
public class SimpleSchedulerServiceImpl implements SimpleSchedulerService, Runnable {

    private static final Logger LOG = LoggerFactory.getLogger(SimpleSchedulerServiceImpl.class);
    private static final String JOB_NAME = "simple-scheduler-job";

    @Reference
    private Scheduler scheduler;

    @Reference
    GamesApiService gamesApiService;

    private String lastRunMessage = "Never run";

    @Activate
    protected void activate() {
        ScheduleOptions options = scheduler.EXPR("*/30 * * * * ?");
        options.name(JOB_NAME);
        options.canRunConcurrently(false);

        scheduler.schedule(this, options);
        LOG.info("SimpleSchedulerServiceImpl scheduled");
    }

    @Deactivate
    protected void deactivate() {
        scheduler.unschedule(JOB_NAME);
        LOG.info("SimpleSchedulerServiceImpl unscheduled");
    }

    @Override
    public void run() {
        try {
            List<Game> games = gamesApiService.getGamesByBrand(1);

            if (games != null && !games.isEmpty()) {
                Game firstGame = games.get(0);
                lastRunMessage = "Scheduler ran at " + LocalDateTime.now()
                        + " | First game id=" + firstGame.getId()
                        + " | engine=" + firstGame.getEngine()
                        + " | name=" + firstGame.getName();
            } else {
                lastRunMessage = "Scheduler ran at " + LocalDateTime.now()
                        + " | No games found for brandId 1";
            }

            LOG.info(lastRunMessage);
        } catch (Exception e) {
            lastRunMessage = "Scheduler failed at " + LocalDateTime.now();
            LOG.error("Simple scheduler failed", e);
        }
    }

    @Override
    public String getLastRunMessage() {
        return lastRunMessage;
    }
}