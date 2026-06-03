package com.adobe.aem.guides.wknd.core.servlets;

import com.adobe.aem.guides.wknd.core.models.Game;
import com.adobe.aem.guides.wknd.core.services.GamesApiService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;

@Component(
        service = Servlet.class,
        property = {
                "sling.servlet.methods=GET",
                "sling.servlet.paths=/bin/wknd/gameById",
                "sling.servlet.extensions=json"
        }
)
public class GamesByIdServlet extends SlingSafeMethodsServlet {

    @Reference
    private GamesApiService gamesApiService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        String idParam = request.getParameter("id");
        long id;

        try {
            id = Long.parseLong(idParam);
        } catch (Exception e) {
            response.setStatus(SlingHttpServletResponse.SC_BAD_REQUEST);
            response.setContentType("application/json");
            response.getWriter().write("{\"error\":\"Invalid or missing id\"}");
            return;
        }

        Game game = gamesApiService.getGameById(id);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        if (game == null) {
            response.setStatus(SlingHttpServletResponse.SC_NOT_FOUND);
            response.getWriter().write("{\"error\":\"Game not found\"}");
            return;
        }

        objectMapper.writeValue(response.getWriter(), game);
    }
}