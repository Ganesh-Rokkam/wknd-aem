package com.adobe.aem.guides.wknd.core.services;

import com.adobe.aem.guides.wknd.core.models.Game;
import java.util.List;

public interface GamesApiService {

    List<Game> getGamesByBrand(long brandId);

    Game getGameById(long id);
}