package com.adobe.aem.guides.wknd.core.services.workflow;

import com.adobe.granite.workflow.WorkflowException;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.exec.WorkflowProcess;
import com.adobe.granite.workflow.metadata.MetaDataMap;
import org.apache.commons.lang3.StringUtils;
import org.apache.sling.api.resource.LoginException;
import org.apache.sling.api.resource.ModifiableValueMap;
import org.apache.sling.api.resource.PersistenceException;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ResourceResolverFactory;
import org.apache.sling.api.resource.ValueMap;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.Map;

@Component(
        service = WorkflowProcess.class,
        property = {
                "process.label=My First Workflow Process"
        }
)
public class MyFirstWorkFlowProcess implements WorkflowProcess {

    private static final Logger LOG =
            LoggerFactory.getLogger(MyFirstWorkFlowProcess.class);

    @Reference
    private ResourceResolverFactory resourceResolverFactory;

    @Override
    public void execute(
            WorkItem workItem,
            WorkflowSession workflowSession,
            MetaDataMap metaDataMap)
            throws WorkflowException {

        String payload = workItem.getWorkflowData().getPayload().toString();

        ResourceResolver resourceResolver = null;
        ResourceResolver workflowResolver = workflowSession.adaptTo(ResourceResolver.class);

        if (workflowResolver != null) {
            LOG.info("WORKFLOW SESSION USER = {}", workflowResolver.getUserID());
        }

        try {
            Map<String, Object> params = new HashMap<>();
            params.put(ResourceResolverFactory.SUBSERVICE, "workflow-process-service");

            resourceResolver = resourceResolverFactory.getServiceResourceResolver(params);
            String workflowUser = workflowResolver != null ? workflowResolver.getUserID() : "null";

            LOG.info("WORKFLOW SESSION USER = {}", workflowUser);
            LOG.info("SERVICE RESOLVER USER = {}", resourceResolver.getUserID());
            LOG.info("Workflow started by {}, but JCR write is done by {}", workflowUser, resourceResolver.getUserID());
            Resource resource = resourceResolver.getResource(payload + "/jcr:content");

            if (resource == null) {
                throw new WorkflowException("jcr:content not found for payload: " + payload);
            }

            ValueMap valueMap = resource.getValueMap();

            String title = valueMap.get("jcr:title", String.class);
            String desc = valueMap.get("jcr:description", String.class);

            String processArgs = metaDataMap.get("PROCESS_ARGS", String.class);
            LOG.info("PROCESS ARGS = {}", processArgs);

            String titleSuffix = "";
            String modifiedBy = "";
            String validation = "";

            String titleSuffix1 = metaDataMap.get("titleSuffix", "");

            String modifiedBy1 = metaDataMap.get("modifiedby", "");

            String validation1 = metaDataMap.get("validationStatus", "passed");

            LOG.info("DIALOG titleSuffix = {}", titleSuffix1);

            LOG.info("DIALOG modifiedBy = {}", modifiedBy1);

            LOG.info("DIALOG validationStatus = {}", validation1);

            if (StringUtils.isNotBlank(processArgs)) {
                String[] argArr = processArgs.split("[,\\n]");

                for (String arg : argArr) {
                    String[] keyValue = arg.split("=", 2);

                    if (keyValue.length == 2) {
                        String key = keyValue[0].trim();
                        String value = keyValue[1].trim();

                        if ("titleSuffix".equals(key)) {
                            titleSuffix = value;
                        }

                        if ("modifiedby".equals(key)) {
                            modifiedBy = value;
                        }

                        if ("validationStatus".equals(key)) {
                            validation = value;
                        }
                    }
                }
            }

            ModifiableValueMap modifiableValueMap = resource.adaptTo(ModifiableValueMap.class);

            if (modifiableValueMap == null) {
                throw new WorkflowException("Could not adapt resource to ModifiableValueMap");
            }

            modifiableValueMap.put("workflowProcessed", true);
            modifiableValueMap.put("newTitle", title + " " + titleSuffix);
            modifiableValueMap.put("modifiedBy", modifiedBy);

            resourceResolver.commit();

            LOG.info("WORKFLOW PAYLOAD = {}", payload);
            LOG.info("WORKFLOW PAYLOAD TITLE = {}", title);
            LOG.info("WORKFLOW PAYLOAD DESCRIPTION = {}", desc);

            workItem.getWorkflowData()
                    .getMetaDataMap()
                    .put("pageTitle", title);

            workItem.getWorkflowData()
                    .getMetaDataMap()
                    .put("validationStatus", validation);

            LOG.info("Workflow metadata saved: pageTitle={}, validationStatus={}", title, validation);

        } catch (LoginException | PersistenceException e) {
            LOG.error("Workflow failed for payload {}", payload, e);
            throw new WorkflowException("Workflow failed for payload: " + payload, e);

        } finally {
            if (resourceResolver != null && resourceResolver.isLive()) {
                resourceResolver.close();
            }
        }
    }
}