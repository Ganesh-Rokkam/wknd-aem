package com.adobe.aem.guides.wknd.core.services.workflow;

import com.adobe.granite.workflow.WorkflowException;
import com.adobe.granite.workflow.WorkflowSession;
import com.adobe.granite.workflow.exec.ParticipantStepChooser;
import com.adobe.granite.workflow.exec.WorkItem;
import com.adobe.granite.workflow.metadata.MetaDataMap;
import org.osgi.service.component.annotations.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component(service = ParticipantStepChooser.class,
property = {
        "chooser.label=Dynamic Reviewer Chooser"
})
public class DynamicReviewChooser implements ParticipantStepChooser{

    private static final Logger LOG = LoggerFactory.getLogger(DynamicReviewChooser.class);

    @Override
    public String getParticipant(WorkItem workItem, WorkflowSession workflowSession, MetaDataMap metaDataMap) throws WorkflowException {

        String payload = workItem.getWorkflowData().getPayload().toString();
        if (payload.contains("/adventures")) {

            LOG.info("Assigned to administrators for {}", payload);

            return "administrators";

        } else if (payload.contains("/magazine")) {

            LOG.info("Assigned to workflow-magz for {}", payload);

            return "ganesh-workflow-test-user";

        }

        LOG.info("Assigned to workflow-administrators for {}", payload);

        return "workflow-administrators";
    }
}
