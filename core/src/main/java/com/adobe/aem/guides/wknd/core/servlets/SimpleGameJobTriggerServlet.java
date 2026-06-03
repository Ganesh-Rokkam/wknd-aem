package com.adobe.aem.guides.wknd.core.servlets;

import com.adobe.aem.guides.wknd.core.services.SimpleJobService;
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
                "sling.servlet.paths=/bin/wknd/trigger-game-job"
        }
)
public class SimpleGameJobTriggerServlet extends SlingSafeMethodsServlet {

    @Reference
    private SimpleJobService simpleJobService;

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        String brandIdParam = request.getParameter("brandId");
        long brandId;

        try {
            brandId = Long.parseLong(brandIdParam);
        } catch (Exception e) {
            response.setContentType("text/plain");
            response.getWriter().write("Invalid or missing brandId");
            return;
        }

        simpleJobService.triggerGameJob(brandId);

        response.setContentType("text/plain");
        response.getWriter().write("Game job triggered for brandId: " + brandId);
    }
}