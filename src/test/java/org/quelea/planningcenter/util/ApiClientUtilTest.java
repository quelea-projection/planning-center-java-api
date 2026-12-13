package org.quelea.planningcenter.util;

import org.junit.jupiter.api.Test;
import org.quelea.planningcenter.http.ApiClient;

import static org.junit.jupiter.api.Assertions.*;

class ApiClientUtilTest {

    @Test
    void appendPath() {
        ApiClient base = new ApiClient.Builder()
                .baseUrl("https://test.com/")
                .build();

        String toAppend = "hello/world/";

        ApiClient expected = new ApiClient.Builder()
                .baseUrl("https://test.com/hello/world/")
                .build();
        ApiClient actual = ApiClientUtil.appendPath(base, toAppend);

        assertEquals(expected.baseUrl(), actual.baseUrl());

    }
}