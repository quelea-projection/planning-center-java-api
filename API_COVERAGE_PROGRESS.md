# API coverage progress

Objective: comprehensive Planning Center API coverage, preserving existing APIs. Work proceeds in independently tested commits. Published API reference: https://api.planningcenteronline.com/docs/apps

- Completed: multipart file-upload request using the separate Planning Center upload host (raw response).
- Completed: Current API organization, person and current-user reads, including person organization association.
- Completed: Webhooks API event and delivery reads and event ignore/redeliver actions (raw action responses). Event subscription/person relationships remain to audit.
- Completed: Webhooks API organization and available-event reads; subscription collection/individual reads, create, update, delete and rotate-secret action (raw action response).
- Completed: webhook HMAC-SHA256 authenticity verification for raw delivery bytes.
- Completed: authenticated same-origin raw requests for APIs without typed wrappers; typed resource coverage remains incomplete.
- Completed: OAuth token introspection and revocation.
- Completed: OAuth scope selection for other Planning Center applications (Services remains the default).
- Completed: Services plan-note and plan-note-category collection reads (including filtering/pagination parameters).
- Completed: plan and template note reads, creation, updates and deletion.
- Completed: individual plan-note-category reads and template-note category association.
- Completed: Services plan-template collection and individual reads, with item, note and team-member collection and individual paths; template item and member writes follow OpenAPI (the vertex reference does not list template member creation).
- Completed: Services plan-template create, update and delete operations; plan and template query options and response fields audited.
- Completed: Services plan and plan-template item reorder actions.
- Completed: service-type plan-time collection/individual reads and individual writes; plan-scoped plan-time creation. Reminder array and documented map shapes are tested locally; map team IDs must fit the existing integer API and real response shape remains unverified.
- Completed: Services plan, plan-item, song, arrangement and key create, update and delete endpoints; item and music resource query options and response fields audited. Added omitted Organization, Item, PlanPerson, Series and TeamLeader response fields; additional response-model fixtures cover music, scheduling, person, template, tags and live resources.
- Completed: Services service-type and media create, update and delete endpoints; media and service-type query parameters audited. Folder Campus linkage and documented singular ancestor mapping are supported.
- Completed: Services media archive (immediate or scheduled) and unarchive actions.
- Completed: Services arrangement archive and unscoped arrangement reads. Restore exposes both the reference-listed scoped URL and the inferred unscoped route; the reference says the unscoped endpoint is required, so live verification remains.
- Completed: Services arrangement section collection and individual reads.
- Completed: Services organization/service-type team collections, individual reads, service-type team creation and team archive/unarchive actions (raw action responses); plan signup teams, team people and service-type reads; service-type scoped team reads; team attributes, creation document and query parameters audited. Temporary capability fields are exposed with the reference warning. OpenAPI lists root team creation while the vertex reference lists creation under a service type.
- Completed: Services team position collection and individual reads, position tags and team associations, and scoped assignment queries and writes; verified entries reconciled with existing tests.
- Completed: Services team-leader reads and person/team associations, including individual nested routes.
- Completed: Services person team-position assignment reads, writes and person/position associations; team-scoped people, service-type and position-assignment routes.
- Completed: Services person text setting collection and individual reads, and updates.
- Completed: Services person email collection and individual reads.
- Completed: Services person service-type collapse and expand actions.
- Completed: Services chat reads with sparse fields; OpenAPI uses /chat while the vertex reference uses /chats, and both routes are exposed pending live verification.
- Completed: Services report-template collection and individual reads.
- Completed: Services email template CRUD and render action (raw render response).
- Completed: Services person blockout CRUD and blockout-date reads, and exception reads and creation; conflicts remain to audit.
- Completed: Services available-signup and signup-sheet reads, scheduled people, metadata and sheet acceptance (raw action response).
- Completed: Services time-preference-option collection and individual reads.
- Completed: Services public-view collection and individual reads.
- Completed: Services plan-person time reads by service type or person assignment.
- Completed: Services person plan-person reads, updates, deletion and associations; plan team-member creation.
- Completed: Services split-team rehearsal assignment CRUD and team association.
- Completed: Services series collection and individual reads, series plan reads, plan series association and linked Publishing episode identifiers.
- Completed: Services next- and previous-plan associations, nested plan resource routes and unscoped plan reads.
- Completed: Services service-type create-plans raw action and request builder using a [Planning Center staff example](https://github.com/planningcenter/developers/issues/1256#issuecomment-2575791423); ordered templates and optional source plan are supported. An older staff example uses a different type; callers can still provide a raw body.
- Added: Services plan autoschedule raw action and builder matching the vertex example; the singular relationship key differs from JSON:API and requires live verification.
- Completed: Services plan attendance and contributor collection and individual reads, including series-scoped routes.
- Completed: Services Live controller collection and individual reads.
- Completed: Services Live reads, writes, actions and associations; the vertex reference and OpenAPI list different parent scopes for some operations; nested Live routes follow OpenAPI.
- Completed: Services plan needed-position CRUD and series-scoped team/time associations listed by OpenAPI.
- Completed: Services plan item-assignment reads, creation and deletion, including person and team-position linkages.
- Completed: Services item-note CRUD and category reads, including last-scheduled-item category association.
- Completed: Services item-time collection and individual reads.
- Completed: Services custom-slide CRUD under plan items and reads under last-scheduled items.
- Completed: Services plan item song, arrangement, key, media, selected attachment and selected background associations, including nested individual operations listed by OpenAPI.
- Completed: Services person scheduling-preference reads, including household member relationships.
- Completed: Services schedules and plan my-schedules reads, schedule associations and accept/decline actions; nested person schedule and plan-person related resource operations listed by OpenAPI.
- Completed: Services current-person, person read/update, documented attributes and query parameters; tag assignment and tag/group reads audited.
- Completed: Services person, song, arrangement and media tag assignment actions; requests replace the complete tag set.
- Completed: Services tag groups, group folder and tags, including OpenAPI-listed nested folder operations; tag collections and individual tag reads on people, songs, arrangements, media and groups.
- Completed: Services song- and media-schedule collection and individual reads, song last scheduled item lookup and nested song resource routes from OpenAPI.
- Completed: Services attachment-type reads and group relationship; correct mapping for aliases.
- Completed: Services media attachment zoom CRUD; attachment collection scopes, media open/preview and arrangement archive/attachment paths audited.
- Completed: Services attachment preview action, media attachment read/update/delete, arrangement attachment creation, service type and plan all-attachment collections, attachment sparse-field queries, scoped attachment writes and reads across eight OpenAPI parent paths, and the polymorphic attachable relationship for the seven documented resource types.
- Completed: Services folder reads and writes, including nested folder and service-type operations listed by OpenAPI; the vertex reference lists nested collections only.
- Completed: plan and template import action endpoints, accepting caller-provided JSON:API request bodies and returning import metadata; action tests cover options, errors and item reordering.
- Services endpoint-by-endpoint audit inventory: [SERVICES_ENDPOINT_INVENTORY.md](SERVICES_ENDPOINT_INVENTORY.md) (439 operations in specification revision 16.5.0; unchecked entries still need individual contract verification).
- Remaining: verify the unresolved Services contracts and live integration, then inventory and implement additional Calendar, Check-Ins, Giving, Groups, People, Publishing, Registrations, API and Webhooks operations against their versioned documentation. Typed support for Current and Webhooks is partial.
- Added: raw Services root plans reads; OpenAPI describes Organization responses despite the plan-like path, so the actual response type remains unverified.
- Documentation gaps: FolderPath, ServiceTypePath, SongbookStatus, SkippedAttachment and BlockoutScheduleConflict vertex references list root routes that collide with the organization endpoint; no distinct routes were found in the published OpenAPI. SkippedAttachment has a registered model but no invented endpoint.
- Tests use local fixtures; real-account integration remains to be verified.

## 0.5.0 dependency migration

- Replaced Retrofit, OkHttp and the third-party JSON:API converter with a JDK
  HTTP transport and a Jackson-backed JSON:API layer. The existing Services,
  Current and Webhooks operation paths remain represented; their public call,
  response and document types have changed. See [the migration guide](MIGRATION_0.5.md).
- Service methods are checked for request construction and local fixture tests
  cover authentication, relationships, pagination, uploads, errors, retries
  and asynchronous behavior. File-backed uploads can stream; response bodies
  are currently buffered in memory.
- Validation: the full Maven suite passed 190 tests on Java 21; a standalone
  consumer and a Gradle consumer ran with only Jackson on the runtime classpath.
- The existing six Services contract uncertainties and lack of end-to-end
  live-account verification remain; this migration does not resolve them.

## Services audit status

- The 2018-11-01 OpenAPI specification revision 16.5.0 contains 439 operations, all represented in `SERVICES_ENDPOINT_INVENTORY.md`. Six entries remain unchecked because the published references conflict or omit a contract needed for verification.
- Both chat URL variants have local fixture tests; an authenticated read is needed to resolve the documented path conflict. The root plans wrappers return raw responses because the documented Organization response is surprising and unverified. An opt-in read-only probe is available for a test account and is tested against a local server.
- The arrangement restore URL is inferred from the instruction to use unscoped arrangements; a controlled real-account check is needed. Autoschedule accepts a caller-provided body, but the published action request shape remains uncertain.
- Services attribute and relationship names have been compared with the published resource schemas. Temporary team capabilities are documented as unsuitable for third-party use; cross-product related resources are represented by identifiers where their full schema is not in Services.
- Validation: `mvn -Dgpg.skip=true clean verify` passed with 160 tests on 2026-12-12. Signing and real-account integration were not verified.
