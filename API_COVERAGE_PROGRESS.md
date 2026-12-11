# API coverage progress

Objective: comprehensive Planning Center API coverage, preserving existing APIs. Work proceeds in independently tested commits. Published API reference: https://api.planningcenteronline.com/docs/apps

- Completed: Services plan-note and plan-note-category collection reads (including filtering/pagination parameters).
- Completed: template note reads, updates and deletes, and plan note creation.
- Remaining in this area: plan-note-category individual reads and note-category associations.
- Completed: Services plan-template collection and individual reads, with item, note and team-member collection paths.
- Completed: Services plan-template create, update and delete operations.
- Remaining: Services plan-template import/reorder actions, other Services resources, actions and write operations; then Calendar, Check-Ins, Current, Giving, Groups, People, Publishing, Registrations, API and Webhooks. Each requires an endpoint-by-endpoint inventory against the current versioned documentation and tests. Existing Services support is partial, not full coverage.
- Tests use local fixtures; real-account integration remains to be verified.
