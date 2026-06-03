package com.adobe.aem.guides.wknd.core.services.workflow;

import com.day.cq.workflow.WorkflowException;
import com.day.cq.workflow.WorkflowSession;
import com.day.cq.workflow.exec.WorkItem;
import com.day.cq.workflow.exec.WorkflowProcess;
import com.day.cq.workflow.metadata.MetaDataMap;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = WorkflowProcess.class, immediate = true,
        property = {
                "process.label=Read Metadata Process"
        })
public class WorkflowReadMetaDataProcess implements WorkflowProcess{
    private static final Logger LOG = LoggerFactory.getLogger(WorkflowReadMetaDataProcess.class);

    @Override
    public void execute(WorkItem workItem, WorkflowSession workflowSession, MetaDataMap metaDataMap) throws WorkflowException {
        String pagetitle = workItem.getWorkflowData().getMetaDataMap().get("pageTitle", String.class);
        String validation = workItem.getWorkflowData().getMetaDataMap().get("validationStatus", String.class);

        LOG.info("READ METADATA pageTitle GGGGG={}", pagetitle);

        LOG.info("READ METADATA validationStatus GGGGGG={}", validation);

    }

    }
