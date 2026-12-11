package org.imsglobal.caliper.events;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.imsglobal.caliper.actions.Action;
import org.imsglobal.caliper.entities.resource.CtkHierarchy;
import org.junit.Test;
import org.junit.experimental.categories.Category;

import static org.junit.Assert.assertEquals;

@Category(org.imsglobal.caliper.UnitTest.class)
public class ResourceManagementEventUpdatedTest {

    @Test
    public void updatedActionIsSupportedAndRoundTripsAsJson() throws Exception {
        ObjectMapper mapper = new ObjectMapper();

        assertEquals("\"Updated\"", mapper.writeValueAsString(Action.UPDATED));
        assertEquals(Action.UPDATED, mapper.readValue("\"Updated\"", Action.class));
        ResourceManagementEvent event = ResourceManagementEvent.builder()
                .action(Action.UPDATED)
                .object(CtkHierarchy.builder().id("urn:ctk:hierarchyId:course:edition:0#1").build())
                .build();
        assertEquals("Updated", mapper.valueToTree(event).get("action").asText());
    }
}
