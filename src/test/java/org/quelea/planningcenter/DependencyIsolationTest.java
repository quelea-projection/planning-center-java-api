package org.quelea.planningcenter;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

/** Guards the dependency-removal goal against accidental transitive additions. */
class DependencyIsolationTest {
    @Test void removedLibrariesAreAbsentFromTheTestRuntime() {
        for (String type : new String[] {
                "okhttp3.OkHttpClient", "retrofit2.Retrofit", "okio.Buffer",
                "kotlin.jvm.internal.Intrinsics", "com.github.jasminb.jsonapi.ResourceConverter",
                "org.jetbrains.annotations.NotNull"
        }) {
            assertThrows(ClassNotFoundException.class, () -> Class.forName(type), type);
        }
    }
}
