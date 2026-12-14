package org.imsglobal.caliper.events;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.imsglobal.caliper.actions.Action;
import org.imsglobal.caliper.entities.resource.CtkHierarchy;
import org.junit.Test;
import org.junit.experimental.categories.Category;

import static org.junit.Assert.assertEquals;

@Category(org.imsglobal.caliper.UnitTest.class)
public class ResourceManagementEventMutableContentUpdatedTest {

    @Test
    public void mutableContentUpdatedActionIsSupportedAndRoundTripsAsJson() throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        assertEquals("\"MutableContentUpdated\"", mapper.writeValueAsString(Action.MUTABLE_CONTENT_UPDATED));
        assertEquals(Action.MUTABLE_CONTENT_UPDATED, mapper.readValue("\"MutableContentUpdated\"", Action.class));
        ResourceManagementEvent event = ResourceManagementEvent.builder()
                .action(Action.MUTABLE_CONTENT_UPDATED)
                .object(CtkHierarchy.builder().id("urn:ctk:hierarchyId:course:edition:0#1").build())
                .build();
        assertEquals("MutableContentUpdated", mapper.valueToTree(event).get("action").asText());
    }
}
