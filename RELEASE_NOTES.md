# Release notes

## 0.5.0

This breaking release replaces Retrofit and OkHttp with the JDK HTTP client and
uses a library-owned JSON:API layer backed by Jackson. Calls, responses and
request bodies now use types in `org.quelea.planningcenter.http`, and JSON:API
documents use `org.quelea.planningcenter.jsonapi`. See
[the migration guide](MIGRATION_0.5.md) for examples.

## 0.4.1

Updates runtime dependencies, including Jackson, OkHttp and the JSON:API
converter, and updates the Lombok and JUnit build dependencies. This addresses
the known Jackson dependency advisories affecting 0.4.0. Java 21 remains the
minimum runtime and build version.

The updated versions are Jackson 2.23.0, OkHttp 5.5.1, JSON:API Converter
0.15, Lombok 1.18.48 and JUnit Jupiter 6.1.3. Retrofit remains at 3.0.0, its
latest stable release at the time of preparation.

OkHttp 5.5.1 has an [unreviewed certificate-pinning advisory](https://github.com/advisories/GHSA-p22c-cv6w-qc6x)
with no patched release listed. It concerns configured certificate pins and
trailing-dot hostnames; this library does not configure certificate pinning.
Applications using OkHttp separately should assess whether it affects them.
Applications that explicitly depend on OkHttp 4 should align that dependency
with OkHttp 5.5.1: the OkHttp 4 and 5 JVM artifacts use different Maven
coordinates but contain classes in the same packages.

## 0.4.0

This release expands the Planning Center Services client with many additional
resources, actions and write operations. It also adds Current and Webhooks API
support, authentication and pagination helpers, and more complete Javadoc.

### Requirements and upgrading

**Java 21 or later is required to build and run this version.** Version 0.4.0
contains source and binary incompatible API changes from 0.3.1. Update and
recompile applications and dependent libraries; replacing the JAR without
recompiling can cause `NoSuchMethodError`.

The Maven coordinates are:

```xml
<dependency>
    <groupId>org.quelea</groupId>
    <artifactId>planning-center</artifactId>
    <version>0.4.0</version>
</dependency>
```

The most significant model changes are:

| API | 0.3.1 | 0.4.0 |
| --- | --- | --- |
| Service model timestamps, such as `Arrangement.getCreatedAt()` | `LocalDateTime` | `Instant` |
| Services `Person.getBirthdate()` and `getAnniversary()` | `LocalDateTime` | `LocalDate` |
| `TimePreferenceOption.getDayOfWeek()` | `String` | `Integer` |
| `Attachment.getPageOrder()` | `List<String>` | `String` |
| `ItemNote.getCategoryName()` | `int` | `String` |

The corresponding setters have changed types as well. Timestamp changes apply
across multiple Services models, including plans, plan times, songs, people,
items and attachments. An `Instant` represents a point on the timeline; convert
it to a local date and time using the time zone appropriate for your application.
For example:

```java
Instant createdAt = arrangement.getCreatedAt();
LocalDateTime localTime = createdAt == null ? null
        : LocalDateTime.ofInstant(createdAt, ZoneId.of("Europe/London"));
```

Use `java.time.Instant`, `java.time.LocalDateTime` and `java.time.ZoneId` imports
for that example, and choose the zone for the organisation or user rather than
assuming the example zone applies to everyone. Birthdates and anniversaries are
date-only values; do not treat them as timestamps.

OAuth token exchanges now check HTTP responses and required token fields. Code
that performs a token exchange or triggers a refresh should handle
`UncheckedIOException` on network failures or invalid token responses. Persist
rotated refresh tokens securely through `RefreshTokenUpdater`.

### Highlights

- Expanded Services coverage, including plan notes and templates, plan and item
  writes and imports, scheduling, teams and positions, songs and arrangements,
  media, attachments, tags and many related resources. Typed write helpers are
  available for common JSON:API request bodies.
- Personal access token authentication, OAuth scope configuration, a local
  authorization-code flow with state and PKCE, and OAuth token introspection
  and revocation.
- Typed Current and Webhooks API operations, webhook authenticity verification,
  multipart file upload, and authenticated raw requests for endpoints without
  a typed wrapper.
- Opt-in synchronous pagination and rate-limit retry helpers. Collection calls
  otherwise return one page, and retry is not automatic.
- Expanded Javadoc, including the Lombok-generated model accessors and builders.

### Coverage and verification limits

The Services inventory records 439 operations from the published 2018-11-01
OpenAPI specification, revision 16.5.0. All are represented, but six remain
unchecked because the published references conflict or omit contract details:
two chat routes, two root plan reads, autoschedule's request shape, and the
arrangement restore route. Raw requests or alternative routes are exposed where
appropriate; consult the [Services inventory](SERVICES_ENDPOINT_INVENTORY.md)
and [coverage progress](API_COVERAGE_PROGRESS.md) for details.

Tests use local fixtures; this release has not been verified end to end against
a live Planning Center account. In particular, the uncertain operations and
account-specific permissions still need live verification. Typed support for
Planning Center products beyond Services, Current and Webhooks remains limited;
raw requests are available when a typed operation is not provided.
