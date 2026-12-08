# Planning Center API

This is a Java implementation of the planning center API (v2). It's written to be used with Quelea, but has no Quelea-specific dependencies, so can easily be used elsewhere.

## Setup

### Maven
    <dependency>
    	<groupId>org.quelea</groupId>
    	<artifactId>planning-center</artifactId>
    	<version>0.2</version>
    </dependency>

### Gradle
    Compile 'org.quelea:planning-center:0.2'

At present only a subset of the "services" API is implemented, as that's all Quelea needs. We're more than happy to accept PR's for expanding this, however.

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
            .withRefreshTokenUpdater(t -> System.out.println("New refresh token: " + t));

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

Collection service `get(Map<String, String>)` overloads accept Planning Center query parameters, including `per_page` and `offset`. Responses represent a single page; request subsequent offsets until all records are retrieved. The plans overload retains its default includes; callers may also supply their own query parameters.

Person birthdates and anniversaries use `LocalDate`, and time preference days use `Integer`, matching the API. These types differ from earlier releases.
