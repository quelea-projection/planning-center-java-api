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
- Completed: template note reads, updates and deletes, and plan note creation.
- Completed: individual plan-note-category reads and template-note category association.
- Completed: Services plan-template collection and individual reads, with item, note and team-member collection paths.
- Completed: Services plan-template create, update and delete operations.
- Completed: Services plan and plan-template item reorder actions.
- Completed: service-type plan-time collection/individual reads and individual writes; plan-scoped plan-time creation.
- Completed: Services plan, plan-item, song, arrangement and key create, update and delete endpoints.
- Completed: Services service-type and media create, update and delete endpoints.
- Completed: Services media archive (immediate or scheduled) and unarchive actions.
- Completed: Services arrangement archive and unarchive through its unscoped route.
- Completed: Services arrangement section collection and individual reads.
- Completed: Services organization/service-type team collections, individual reads, service-type team creation and team archive/unarchive actions (raw action responses).
- Completed: Services team position collection and individual reads, plus position tags and team associations.
- Completed: Services person team-position assignment reads, writes and person/position associations.
- Completed: Services person text setting collection and individual reads, and updates.
- Completed: Services report-template collection and individual reads.
- Completed: Services email template CRUD and render action (raw render response).
- Completed: Services individual person reads and updates.
- Completed: Services person, song, arrangement and media tag assignment actions; requests replace the complete tag set.
- Completed: Services tag groups, group folder and tags; tag collections on people, songs, arrangements and media, and individual media tag reads.
- Completed: Services song- and media-schedule collection and individual reads.
- Completed: Services attachment preview action, media attachment read/update/delete, and arrangement attachment creation.
- Completed: Services folder individual reads, create/update/delete and nested folder/service-type collection paths.
- Completed: plan and template import action endpoints, accepting caller-provided JSON:API request bodies and returning import metadata.
- Services endpoint-by-endpoint audit inventory: [SERVICES_ENDPOINT_INVENTORY.md](SERVICES_ENDPOINT_INVENTORY.md) (439 operations in specification revision 16.5.0; unchecked entries still need individual contract verification).
- Remaining: other Services resources, actions and write operations; then Calendar, Check-Ins, Giving, Groups, People, Publishing, Registrations, API and Webhooks. Each requires an endpoint-by-endpoint inventory against the current versioned documentation and tests. Existing Services support is partial, not full coverage.
- Tests use local fixtures; real-account integration remains to be verified.
