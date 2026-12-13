# Planning Center API

This is a Java implementation of the planning center API (v2). It's written to be used with Quelea, but has no Quelea-specific dependencies, so can easily be used elsewhere.

## Setup

Java 21 or later is required to build and use this library. The dependency
examples below refer to version 0.5.0; check that it has been published before
using them. See [the release notes](RELEASE_NOTES.md) for migration details.
For changes from 0.4.1, see [the 0.5 migration guide](MIGRATION_0.5.md).

### Maven
    <dependency>
        <groupId>org.quelea</groupId>
        <artifactId>planning-center</artifactId>
        <version>0.5.0</version>
    </dependency>

### Gradle
    implementation 'org.quelea:planning-center:0.5.0'

The library provides typed access to a broad range of Services resources and operations, alongside raw requests for endpoints without a typed wrapper. See [the Services endpoint inventory](SERVICES_ENDPOINT_INVENTORY.md) and [API coverage progress](API_COVERAGE_PROGRESS.md) for tested coverage and documented uncertainties.

The Javadoc explains authentication, resource navigation, request execution,
pagination, write helpers and model fields. Generate it locally with
`mvn javadoc:javadoc` and open `target/site/apidocs/index.html`. The build
also attaches a Javadoc JAR; both outputs include Lombok-generated accessors
and builders.

Basic "getting started" example:

    ClientDetails cd = ClientDetails.builder()
            .clientId("OAUTH_APP_CLIENT_ID")
            .clientSecret("OAUTH_APP_SECRET")
            .build();
    AuthToken token = OAuthRedirectFlow.builder()
            .clientDetails(cd)
            .redirect("http://localhost:61937") //Just for a demo example
            .build()
            .listenLocally(Duration.ofSeconds(10), Main::openBrowser)
            .get()
            .withRefreshTokenUpdater(t -> secureTokenStore.save(t)); // Persist securely; propagate storage errors

    PlanningCenterClient client = new PlanningCenterClient(token);

    Organization org = client.services().api().get().execute().body().get();

...with the following utility method:
    
    private static void openBrowser(String url) {
        try {
            Desktop.getDesktop().browse(URI.create(url));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

Collection service `get(Map<String, String>)` overloads accept Planning Center query parameters, including `per_page` and `offset`. Responses represent a single page; request subsequent offsets until all records are retrieved. The collection overloads retain default includes unless the map supplies its own `include` value.

Person birthdates and anniversaries use `LocalDate`, and time preference days use `Integer`, matching the API. API timestamps use `Instant`, and attachment page order uses `String`. These types differ from earlier releases.

## Releasing

The artifact is `org.quelea:planning-center`. Building, testing and running the
library require Java 21 or later; the library is compiled targeting Java 21.
Before releasing, verify runtime compatibility with the Java versions you support.

1. Choose an unpublished version, update `pom.xml` and the dependency examples above, and commit the release changes. Central releases are immutable.
2. Run `mvn clean verify` and inspect the generated main, sources and Javadoc JARs.
3. Configure a Sonatype Central Portal user token in Maven's `settings.xml` under server ID `central`, ensure the account can publish the `org.quelea` namespace, and configure GPG with an available signing key and published public key. Keep credentials and the private key outside the repository.
4. Run `mvn -P gpg deploy`. This signs and uploads the artifacts. The configured `autoPublish` setting publishes after validation; verify the deployment status in the Central Portal. This command publishes externally.
5. Tag the exact release commit, push the commit and tag, and announce the new version.

See [Sonatype's Maven publishing guide](https://central.sonatype.org/publish/publish-portal-maven/) and [signing requirements](https://central.sonatype.org/publish/requirements/gpg/). The plugin's snapshot publishing support requires separate Central Portal setup.

API callers should handle `429` responses and respect `Retry-After`; see [Planning Center rate limiting](https://api.planningcenteronline.com/docs/overview/rate-limiting/).

For a single organization's own scripts, a Planning Center personal access token can be used with `PlanningCenterClient.withPersonalAccessToken(clientId, secret)`. Keep both values secret. Distributed integrations serving multiple organizations should use OAuth.

To prepare multiple Services plans, `ServiceTypeCreatePlans.document(attributes, planId, templateIds)` builds the request body from a [Planning Center staff example](https://github.com/planningcenter/developers/issues/1256#issuecomment-2575791423). Template IDs retain their order; pass `null` to omit the source plan or template relationship. Send the body through `client.services().serviceType(id).api().createPlans(body)`. The action returns a raw response, and callers can supply a different request body if needed.

To fetch a complete collection synchronously, use `Pagination.getAll(parameters, client.services().songs().api()::get)`. It follows the API's next-page offset, keeps the supplied filters, and throws `IOException` if a page fails. Existing `get()` calls still fetch one page.

For an opt-in retry of rate-limited GET requests, call `RateLimitRetry.execute(call, maxRetries)`. It waits for the server's numeric `Retry-After` value and retries at most the specified number of times. Without a valid header, or once retries are exhausted, the 429 response is returned to the caller.

`Key.getAlternateKeys()` retains its list-of-strings API. A scalar alternate key is represented as one list entry; if the API returns an object entry, that entry is preserved as a JSON string.

## Verifying uncertain Services reads

An optional read-only probe reports HTTP status and response shape for the documented Chat variants and root plans routes. It first checks the current Services person, uses GET requests only, and reports no IDs, response attributes or credentials. It skips individual-resource checks when a collection has no usable ID. The regular test suite does not run it.

To run it in an authorized test environment, configure `PCO_TEST_CLIENT_ID` and `PCO_TEST_CLIENT_SECRET` through your secure environment, set `PCO_SERVICES_READ_PROBE` to `true`, and run `mvn -Dtest=ServicesLiveReadProbe test`. Do not put credentials in source control or command arguments. A successful read does not verify the request bodies of write actions or either arrangement restore route.
