package com.adobe.aem.guides.wknd.core.services.impl;

import com.adobe.aem.guides.wknd.core.models.Game;
import com.adobe.aem.guides.wknd.core.services.GamesApiService;
import com.adobe.aem.guides.wknd.core.services.SimpleJobService;
import org.apache.sling.event.jobs.Job;
import org.apache.sling.event.jobs.consumer.JobConsumer;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import java.time.LocalDateTime;
import java.util.List;

@Component(
        service = JobConsumer.class,
        property = {
                JobConsumer.PROPERTY_TOPICS + "=" + SimpleJobServiceImpl.JOB_TOPIC,
                JobConsumer.PROPERTY_TOPICS + "=" + SimpleJobServiceImpl.GAME_JOB_TOPIC
        }
)
public class SimpleJobConsumer implements JobConsumer {

    @Reference
    private SimpleJobService simpleJobService;

    @Reference
    private GamesApiService gamesApiService;

    @Override
    public JobResult process(Job job) {
        Object messageObj = job.getProperty("message");
        Object brandIdObj = job.getProperty("brandId");

        if (messageObj != null) {
            String message = String.valueOf(messageObj);
            String result = "Processed job message: " + message + " at " + LocalDateTime.now();
            simpleJobService.setLastJobMessage(result);
            return JobResult.OK;
        }

        if (brandIdObj != null) {
            long brandId = Long.parseLong(String.valueOf(brandIdObj));
            List<Game> games = gamesApiService.getGamesByBrand(brandId);

            if (games != null && !games.isEmpty()) {
                Game firstGame = games.get(0);
                String result = "Processed game job at " + LocalDateTime.now()
                        + " | brandId=" + brandId
                        + " | first game id=" + firstGame.getId()
                        + " | engine=" + firstGame.getEngine()
                        + " | name=" + firstGame.getName();

                simpleJobService.setLastJobMessage(result);
                return JobResult.OK;
            }

            simpleJobService.setLastJobMessage(
                    "Processed game job at " + LocalDateTime.now()
                            + " | brandId=" + brandId
                            + " | no games found"
            );
            return JobResult.OK;
        }

        simpleJobService.setLastJobMessage("Unknown job payload at " + LocalDateTime.now());
        return JobResult.CANCEL;
    }
}