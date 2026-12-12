package org.quelea.planningcenter;

import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

/** Invoke explicitly; never performs writes or logs credentials or response data. */
class ServicesLiveReadProbe {
    @Test void probe() throws Exception {
        Assumptions.assumeTrue("true".equalsIgnoreCase(System.getenv("PCO_SERVICES_READ_PROBE")), "Explicit opt-in required");
        String id = System.getenv("PCO_TEST_CLIENT_ID");
        String secret = System.getenv("PCO_TEST_CLIENT_SECRET");
        if (id == null || id.isEmpty() || secret == null || secret.isEmpty()) throw new IllegalStateException("Test account credentials are not configured");
        for (String result : ServicesReadProbe.run(PlanningCenterClient.withPersonalAccessToken(id, secret))) System.out.println(result);
    }
}
