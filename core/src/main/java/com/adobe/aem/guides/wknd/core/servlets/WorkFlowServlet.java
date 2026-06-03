package com.adobe.aem.guides.wknd.core.servlets;

import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.WorkflowData;
import com.adobe.granite.workflow.model.WorkflowModel;
import org.apache.commons.lang3.StringUtils;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.request.RequestParameter;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.Servlet;
import javax.servlet.ServletException;
import java.io.IOException;

@Component(
        service = Servlet.class,
        property = {
                "sling.servlet.paths=/bin/executeworkflow",
                "sling.servlet.methods=GET"
        }
)
public class WorkFlowServlet extends SlingSafeMethodsServlet {

    private static final Logger LOG = LoggerFactory.getLogger(WorkFlowServlet.class);

    @Override
    protected void doGet(final SlingHttpServletRequest req, final SlingHttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("application/json");

        ResourceResolver resourceResolver = req.getResourceResolver();
        RequestParameter pageParam = req.getRequestParameter("page");

        if (pageParam == null || StringUtils.isBlank(pageParam.getString())) {
            res.setStatus(SlingHttpServletResponse.SC_BAD_REQUEST);
            res.getWriter().write("{\"error\":\"Missing page parameter\"}");
            return;
        }

        String payload = pageParam.getString();

        try {
            WorkflowSession workflowSession = resourceResolver.adaptTo(WorkflowSession.class);

            if (workflowSession == null) {
                res.setStatus(SlingHttpServletResponse.SC_INTERNAL_SERVER_ERROR);
                res.getWriter().write("{\"error\":\"WorkflowSession is null\"}");
                return;
            }

            WorkflowModel workflowModel =
                    workflowSession.getModel("/var/workflow/models/my-first-workflow");

            if (workflowModel == null) {
                res.setStatus(SlingHttpServletResponse.SC_NOT_FOUND);
                res.getWriter().write("{\"error\":\"Workflow model not found\"}");
                return;
            }

            WorkflowData workflowData =
                    workflowSession.newWorkflowData("JCR_PATH", payload);

            String status =
                    workflowSession.startWorkflow(workflowModel, workflowData).getState();

            LOG.info("Started workflow for payload {} with status {}", payload, status);

            res.getWriter().write("{\"status\":\"" + status + "\",\"payload\":\"" + payload + "\"}");

        } catch (Exception e) {
            LOG.error("Failed to start workflow for payload {}", payload, e);

            res.setStatus(SlingHttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            res.getWriter().write("{\"error\":\"Failed to start workflow\"}");
        }
    }
}