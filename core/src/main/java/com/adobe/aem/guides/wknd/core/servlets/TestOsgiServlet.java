package com.adobe.aem.guides.wknd.core.servlets;

import com.adobe.aem.guides.wknd.core.services.TestOsgiService;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.apache.sling.servlets.annotations.SlingServletPaths;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;

@Component(service = Servlet.class)
@SlingServletPaths("/bin/testosgi")
public class TestOsgiServlet extends SlingSafeMethodsServlet {

    @Reference
    private TestOsgiService testOsgiService;

    @Override
    protected void doGet(SlingHttpServletRequest request, SlingHttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        String json = "{"
                + "\"configId\": " + testOsgiService.getConfigId() + ","
                + "\"configText\": \"" + testOsgiService.getConfigText() + "\","
                + "\"messageRefConcat\": \"" + testOsgiService.readMessageConcat() + "\""
                + "}";

        response.getWriter().write(json);
    }
}