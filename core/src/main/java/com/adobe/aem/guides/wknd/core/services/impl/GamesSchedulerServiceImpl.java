package com.adobe.aem.guides.wknd.core.services.impl;

import com.adobe.aem.guides.wknd.core.models.Game;
import com.adobe.aem.guides.wknd.core.services.GamesApiService;
import com.adobe.aem.guides.wknd.core.services.GamesSchedulerService;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.propertytypes.ServiceDescription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Component(
        service = {GamesSchedulerService.class, Runnable.class},
        immediate = true,
        property = {
                "scheduler.expression=*/30 * * * * ?",
                "scheduler.concurrent=false"
        }
)
@ServiceDescription("WKND Games Scheduler Service")
public class GamesSchedulerServiceImpl implements GamesSchedulerService, Runnable {

    private static final Logger LOG = LoggerFactory.getLogger(GamesSchedulerServiceImpl.class);

    @Reference
    private GamesApiService gamesApiService;

    @Activate
    protected void activate() {
        LOG.info("GamesSchedulerServiceImpl activated");
    }

    @Override
    public void run() {
        try {
            LOG.info("Games scheduler started");

            List<Game> games = gamesApiService.getGamesByBrand(1);

            if (games != null && !games.isEmpty()) {
                Game firstGame = games.get(0);
                LOG.info("Games scheduler first game id: {}", firstGame.getId());
                LOG.info("Games scheduler first game engine: {}", firstGame.getEngine());
                LOG.info("Games scheduler first game name: {}", firstGame.getName());
            } else {
                LOG.info("Games scheduler found no games for brandId 1");
            }
        } catch (Exception e) {
            LOG.error("Games scheduler failed", e);
        }
    }
}