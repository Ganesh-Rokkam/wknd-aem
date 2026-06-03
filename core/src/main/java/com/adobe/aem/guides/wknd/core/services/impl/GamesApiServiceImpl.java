package com.adobe.aem.guides.wknd.core.services.impl;

import com.adobe.aem.guides.wknd.core.models.Game;
import com.adobe.aem.guides.wknd.core.services.GamesApiConfigService;
import com.adobe.aem.guides.wknd.core.services.GamesApiService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

@Component(service = GamesApiService.class, immediate = true)
public class GamesApiServiceImpl implements GamesApiService {

    private static final Logger LOG = LoggerFactory.getLogger(GamesApiServiceImpl.class);

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Reference
    private GamesApiConfigService gamesApiConfigService;

    @Override
    public List<Game> getGamesByBrand(long brandId) {
        HttpURLConnection connection = null;
        InputStream inputStream = null;

        try {
            String apiBaseUrl = gamesApiConfigService.getApiBaseUrl();
            String apiUrl = apiBaseUrl + "/games/by-brand?brandId=" + brandId;
            LOG.info("Calling Games API URL: {}", apiUrl);

            URL url = new URL(apiUrl);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            connection.setRequestProperty("Accept", "application/json");

            int responseCode = connection.getResponseCode();
            LOG.info("Games API response code: {}", responseCode);

            if (responseCode != 200) {
                return Collections.emptyList();
            }

            inputStream = connection.getInputStream();
            String jsonResponse = new java.util.Scanner(inputStream, StandardCharsets.UTF_8.name())
                    .useDelimiter("\\A")
                    .next();

            return objectMapper.readValue(jsonResponse, new TypeReference<List<Game>>() {});
        } catch (Exception e) {
            LOG.error("Error while calling Games API for brandId {}", brandId, e);
            return Collections.emptyList();
        } finally {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Exception e) {
                LOG.warn("Error closing input stream", e);
            }

            if (connection != null) {
                connection.disconnect();
            }
        }
    }

    @Override
    public Game getGameById(long id) {
        HttpURLConnection connection = null;
        InputStream inputStream = null;

        try{
            String apiBaseUrl = gamesApiConfigService.getApiBaseUrl();
            String apiUrl = apiBaseUrl + "/games/by-id?id=" + id;
            LOG.info("Calling Games API by-id URL: {}", apiUrl);
            URL url = new URL(apiUrl);
            connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);
            connection.setRequestProperty("Accept", "application/json");

            int responseCode = connection.getResponseCode();
            LOG.info("Games API by-id response code: {}", responseCode);

            if (responseCode != 200) {
                return null;
            }
            inputStream = connection.getInputStream();
            String jsonResponse = new java.util.Scanner(inputStream, StandardCharsets.UTF_8.name())
                    .useDelimiter("\\A")
                    .next();
            return objectMapper.readValue(jsonResponse, Game.class);
        } catch (Exception e) {
            LOG.error("Error while calling Games API for id {}", id, e);
            return null;
        } finally {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (Exception e) {
                LOG.warn("Error closing input stream", e);
            }

            if (connection != null) {
                connection.disconnect();
            }
        }
    }
}