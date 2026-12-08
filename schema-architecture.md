# Target Application Architecture

This document describes the proposed target for a desktop application that manages production sites and machines, monitors configured directories, and converts matching files.

## Proposed System Architecture

<!-- mermaid-checked: no \n, no em-dash/en-dash, no {} in labels, subgraphs are id["label"], arrows are -->|"label"|, all subgraphs closed by end, ids unique -->
```mermaid
flowchart TD
    subgraph targetClient["Desktop Client"]
        targetTauri["Tauri desktop shell"]
        targetAngular["Angular application"]
        targetApiClient["Frontend API client"]
    end
    subgraph targetBackend["Spring Boot Application"]
        targetApi["Configuration REST API"]
        targetMonitor["Directory monitor"]
        targetReconcile["Periodic reconciliation scan"]
        targetQueue["Persistent file job queue"]
        targetWorker["File processing worker"]
        targetHandlers["Conversion handler registry"]
        targetWriter["Generated file writer"]
    end
    subgraph targetDatabase["MySQL Database"]
        targetMysql[("MySQL")]
        targetConfiguration["Sites, machines, paths and formats"]
        targetJobs["Batches, file jobs and events"]
        targetCatalogs["Fixed resource catalogs"]
    end
    subgraph targetFileSystem["Configured File System"]
        targetInputDirs["Watched input directories"]
        targetOutputDirs["Generated output directories"]
    end

    targetTauri -->|"hosts"| targetAngular
    targetAngular -->|"uses"| targetApiClient
    targetApiClient -->|"HTTP JSON requests"| targetApi
    targetApi -->|"reads and writes configuration"| targetConfiguration
    targetApi -.->|"returns data and job status"| targetApiClient
    targetApiClient -->|"updates client state"| targetAngular
    targetMonitor -->|"loads active machine settings"| targetConfiguration
    targetInputDirs -->|"file system events"| targetMonitor
    targetReconcile -->|"requests a full scan"| targetMonitor
    targetMonitor -->|"queues stable matching files"| targetQueue
    targetQueue -->|"persists job state"| targetJobs
    targetQueue -->|"claims pending jobs"| targetWorker
    targetWorker -->|"loads format and batch context"| targetConfiguration
    targetWorker -->|"reads source file"| targetInputDirs
    targetWorker -->|"dispatches by handler key"| targetHandlers
    targetHandlers -->|"uses reference data"| targetCatalogs
    targetHandlers -->|"returns converted content"| targetWriter
    targetWriter -->|"writes generated file"| targetOutputDirs
    targetWorker -->|"records batch and processing status"| targetJobs
    targetMysql -->|"contains"| targetConfiguration
    targetMysql -->|"contains"| targetJobs
    targetMysql -->|"contains"| targetCatalogs
```

## Client and Server Responsibilities

- The Angular client sends requests to the REST API and renders the data and job status returned by the server.
- The client does not connect directly to MySQL, monitor directories, select Java conversion handlers, or perform file conversion.
- The server owns validation, business rules, persistence, directory monitoring, job scheduling, conversion, file I/O, and processing history.
- Keep detailed screen layout, modal behavior, and visual design in a separate UI/UX specification.

Suggested use-case API operations:

| Operation | Suggested endpoint |
|---|---|
| List sites | `GET /api/sites` |
| Create a site | `POST /api/sites` |
| List machines for one site | `GET /api/sites/{siteId}/machines` |
| Create a machine for one site | `POST /api/sites/{siteId}/machines` |
| List available conversion formats | `GET /api/conversion-formats` |
| View machine batches and file jobs | `GET /api/machines/{machineId}/processing-jobs` |

### Server-side file monitoring and conversion

1. The monitor loads enabled machine directory settings and conversion formats from MySQL.
2. A file-system event or periodic reconciliation scan finds candidate files. The monitor filters by the selected format's input extension and waits until the file is stable before queuing it.
3. A durable job record is created with the selected conversion-format row and version. A worker claims the job, associates it with the machine's active batch, and selects the implementation using the format's `handler_key`. Reproducibility requires an explicit policy that prevents changing formats already referenced by jobs; the current entity does not enforce immutability.
4. The selected Java handler reads the source file and required reference data, applies the business transformation, and returns generated content.
5. The output writer writes to the configured generation directory, preferably through a temporary file followed by an atomic move.
6. The job and batch history record success or failure, timestamps, output path, and an error summary. Failed jobs can be retried or inspected without losing their history.

## Proposed Relational Data Model

Tables with Java entity classes reflect their current mappings below. The file-processing tables and reference catalogs remain proposed until their entity classes are created.

| Table | Main fields and relationships |
|---|---|
| `production_site` | `id`, `name`, `address`, `created_at`, `updated_at`, `enabled` |
| `machine` | `id`, required `production_site_id` FK, nullable `conversion_format_id` FK, `name`, `initial_batch_number` (BIGINT, not null, Java default `0`, non-negative Java validation), `created_at`, `updated_at`, `enabled` (Java default `true`) |
| `machine_rotation_config` | `id`, non-unique required `machine_id` FK, nullable Boolean fields `traverse`, `meneau`, `side_3`, `side_4`, `f1`, `f2`, `f4` (Java defaults `false`), nullable `output_code` (VARCHAR(5)), nullable `processing_condition` (VARCHAR(7)) |
| `machine_directory_config` | `id`, unique required `machine_id` FK, nullable `watch_directory` and `generation_directory` (VARCHAR(1024)), `enabled` (Java default `true`), nullable `last_scan_at`, required `updated_at` |
| `conversion_format` | One row per format version: `id`, `format_key`, `name`, `version` (positive Java validation), `input_extension`, `output_extension`, `handler_key`, `handler_version`, required `settings_json` (Java default `{}`), `enabled` (Java default `true`), `created_at`; unique `format_key` and `version` together |
| `machine_batch` | `id`, required `machine_id` FK, nullable `batch_number` (Java default `0`, non-negative Java validation), `status` (Java default `PAUSED`), nullable `opened_at` (set when status becomes `RUNNING`), nullable `closed_at` (set when status becomes `CLOSED`), `updated_at`; the entity has no `created_at` |
| `file_processing_job` | `id`, `machine_id` FK, optional `batch_id` FK, `conversion_format_id` FK to the selected format row and version, source path and fingerprint, output path, status, attempt count, timestamps, error summary |
| `file_processing_event` | Optional append-only audit events: `id`, `job_id` FK, event type, timestamp, details |
| Resource catalogs | Fixed reference tables such as `fiche`, `color`, `profile`, and `hardware`, with relationships added when business rules are defined |

### Relationships and constraints

- One production site has many machines. A machine belongs to one site.
- A machine has at most one directory configuration, but may have many rotation configuration rows. The rotation relation is many-to-one from configuration to machine; `machine_id` is not unique there.
- A machine may have no conversion format, or reference one exact conversion-format row. The entity permits changing a format row; immutable version history is not enforced by the current model. If jobs need reproducible historical formats, enforce a versioning policy before jobs are implemented.
- A machine can have many batches over time. The entity does not enforce that only one batch per machine can be active; add that business rule in application logic or the database if required.
- A batch can contain many file-processing jobs. Each job records the machine, batch, source file, selected conversion format version, result, and timestamps. Suggested states are `QUEUED`, `PROCESSING`, `SUCCEEDED`, and `FAILED`. These job records are proposed and have no entity mappings yet.
- Use a stable file fingerprint and a job idempotency key to prevent duplicate processing. Define the key so that intentional reprocessing with a new format version remains possible.

The Java entities define rotation-field types and string lengths. The business meaning and valid combinations of those fields, plus the relationships between fixed catalogs and conversion handlers, still need confirmation.

## Business Conversion Routing

Do not store a Java class name, method name, script path, or executable code in MySQL. Store a stable key such as `frame.export.v1` in `conversion_format.handler_key`; the backend maps that key to a registered implementation of a Java `ConversionHandler` interface. A format can also store its input and output extensions and validated settings.

This keeps business code in the application, makes configuration data non-executable, and lets new conversion handlers be added without changing the file-watching pipeline. Store the handler and format version on each job so past results can be traced to the logic that produced them. Unknown keys or invalid settings should fail the job explicitly and record the reason.

## Server-Side Method and Database Recommendations

- Keep the backend as a modular monolith initially, with clear modules for site and machine configuration, reference data, file monitoring, conversion, and processing history. This gives a simple deployment now while leaving room to separate the worker later.
- Keep REST controllers thin. Have them validate request shape, call one application service per use case, and return response DTOs. Do not expose JPA entities directly through the API.
- Name application methods after business actions, such as `createSite`, `registerMachine`, `enqueueDiscoveredFile`, `processFileJob`, and `retryFileJob`. The worker should invoke a `ConversionHandler` through the registry; the controller should not call file-conversion code directly.
- Use short database transactions for configuration changes and job state transitions. Never keep a database transaction open while waiting for a file or performing a long conversion.
- Use MySQL foreign keys, unique constraints, and indexes for relationships and lookup paths. Normalize site, machine, batch, conversion-format, and fixed-catalog data; reserve JSON for validated, versioned settings that genuinely differ by handler.
- Treat `file_processing_job` as the authoritative per-file processing record. Keep status, attempts, timestamps, output path, and error summary there. Add `file_processing_event` only when a full append-only transition audit is required; application logs alone are not a processing-history database.
- Start with a MySQL-backed queue and idempotent jobs. Add leases or equivalent claims for workers, bounded retries, and recovery of jobs left in `PROCESSING` after a crash. Introduce a message broker only when measured volume or deployment needs justify it.
- If an API request starts a long-running conversion, return `202 Accepted` with a job identifier; provide a status endpoint rather than keeping the HTTP request open. Directory discovery should enqueue work through the same job pipeline.
- Store directory paths and metadata in MySQL, not file contents. Validate that configured paths are accessible and confined to approved roots, and write generated files atomically.
- The entity validation requires extensions to start with a dot and allows uppercase characters. Use lowercase consistently as an application convention (for example, `.lot`). Store rotation values using the types in the Java entity; confirm their business meaning and valid combinations.

## Scalability and Reliability

- Start as a modular Spring Boot application with separate configuration API, file-monitoring, and processing-worker modules. Keep the worker behind a queue interface so it can be deployed separately later.
- Use a MySQL-backed job queue initially. Workers should claim jobs with a lease or equivalent coordination so multiple workers cannot process the same job concurrently. Move to a message broker only when throughput or operational needs justify it.
- Combine file-system events with periodic reconciliation scans because file-system notifications can be missed, especially on network shares.
- Wait for a file to stop changing before processing it; use fingerprints, retries, explicit statuses, and atomic output writes to handle duplicate events and partial files.
- The process running the monitor and worker must have read access to watched directories and write access to generation directories. Validate configured paths and restrict them to approved roots.
- Keep reference data separate from machine configuration and conversion settings so it can be reused by multiple sites and machines.

## Decisions to Confirm Before Implementation

- Where will the monitoring worker run: on the desktop, on a central server, or on a host with mounted production shares?
- How is a lot assigned to a file: entered by an operator, read from the filename, or derived from another source?
- What are the valid combinations and business meanings of the rotation fields?
- What output naming and overwrite policy should apply when a generated filename already exists?
- Which fixed catalogs are global, and which are specific to a site, machine, or conversion format?
- What authentication and user permissions are required for creating sites, machines, and directory configurations?
