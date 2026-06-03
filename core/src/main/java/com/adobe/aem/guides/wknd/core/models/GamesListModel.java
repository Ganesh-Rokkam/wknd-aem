package com.adobe.aem.guides.wknd.core.models;

import com.adobe.aem.guides.wknd.core.services.GamesApiService;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import javax.annotation.PostConstruct;
import java.util.Collections;
import java.util.List;

@Model(
        adaptables = {SlingHttpServletRequest.class, Resource.class},
        defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL
)
public class GamesListModel {

    @ValueMapValue
    private Long brandId;

    @OSGiService
    private GamesApiService gamesApiService;

    private Game firstGame;

    @PostConstruct
    protected void init() {
        if (gamesApiService != null && brandId != null) {
            List<Game> games = gamesApiService.getGamesByBrand(brandId);
            if (games != null && !games.isEmpty()) {
                firstGame = games.get(0);
            }
        }
    }

    public Long getBrandId() {
        return brandId;
    }

    public String getEngine() {
        return firstGame != null ? firstGame.getEngine() : "";
    }

    public List<GameVersion> getVersions() {
        return firstGame != null && firstGame.getVersions() != null
                ? firstGame.getVersions()
                : Collections.emptyList();
    }

    public boolean hasGame() {
        return firstGame != null;
    }

    public Long getFirstGameId() {
        return firstGame != null ? firstGame.getId() : null;
    }
}