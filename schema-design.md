# MySQL Database Design

This is a relational schema proposal based on the entities and relationships in [schema-architecture.md](./schema-architecture.md). It uses normalized tables, primary and foreign keys, and an ER diagram. Fields whose types or business rules are not defined in the architecture are marked for confirmation rather than treated as settled requirements.

## Tables

### Table: production_site
- `id`: BIGINT UNSIGNED, Primary Key, Auto Increment
- `name`: VARCHAR(150), Not Null
- `address`: VARCHAR(255), Nullable
- `enabled`: BOOLEAN, Not Null, Default `TRUE`
- `created_at`: DATETIME(6), Not Null
- `updated_at`: DATETIME(6), Not Null

### Table: machine
- `id`: BIGINT UNSIGNED, Primary Key, Auto Increment
- `production_site_id`: BIGINT UNSIGNED, Foreign Key to `production_site.id`, Not Null
- `conversion_format_id`: BIGINT UNSIGNED, Foreign Key to `conversion_format.id`, Not Null
- `name`: VARCHAR(150), Not Null
- `initial_batch_code`: VARCHAR(100), Nullable; provisioning value only if needed
- `enabled`: BOOLEAN, Not Null, Default `TRUE`
- `created_at`: DATETIME(6), Not Null
- `updated_at`: DATETIME(6), Not Null

### Table: machine_rotation_config
- `id`: BIGINT UNSIGNED, Primary Key, Auto Increment
- `machine_id`: BIGINT UNSIGNED, Foreign Key to `machine.id`, Unique, Not Null
- `traverse`: Type and unit to confirm
- `meneau`: Type and unit to confirm
- `side_3`: Type and unit to confirm
- `side_4`: Type and unit to confirm
- `f1`: Type and unit to confirm
- `f2`: Type and unit to confirm
- `f4`: Type and unit to confirm
- `output_code`: Type and allowed values to confirm
- `processing_condition`: Type and allowed values to confirm

> The architecture does not define whether these configuration values are required, nullable, numeric, or textual. Confirm their units, formats, and allowed ranges before choosing MySQL column types and nullability.

### Table: machine_directory_config
- `id`: BIGINT UNSIGNED, Primary Key, Auto Increment
- `machine_id`: BIGINT UNSIGNED, Foreign Key to `machine.id`, Unique, Not Null
- `watch_directory`: VARCHAR(1024), Nullable; when absent, no watcher is started for the machine
- `generation_directory`: VARCHAR(1024), Not Null
- `enabled`: BOOLEAN, Not Null, Default `TRUE`
- `last_scan_at`: DATETIME(6), Nullable
- `updated_at`: DATETIME(6), Not Null

### Table: conversion_format
- `id`: BIGINT UNSIGNED, Primary Key, Auto Increment
- `format_key`: VARCHAR(100), Not Null
- `name`: VARCHAR(150), Not Null
- `version`: INT UNSIGNED, Not Null
- `input_extension`: VARCHAR(20), Not Null
- `output_extension`: VARCHAR(20), Not Null
- `handler_key`: VARCHAR(150), Not Null
- `handler_version`: VARCHAR(50), Not Null
- `settings_json`: JSON, Nullable
- `enabled`: BOOLEAN, Not Null, Default `TRUE`
- `created_at`: DATETIME(6), Not Null
- Unique constraint: (`format_key`, `version`)

Each format version is immutable. Create a new row for a format change so existing jobs can continue to reference the exact version used.
`format_key` identifies the logical format across versions; `handler_key` selects a Java handler and may be shared by multiple format rows. `handler_version` records the handler version expected by the configuration. The application must resolve `handler_key` through its registered handlers, not load arbitrary classes from the database.

### Table: machine_batch
- `id`: BIGINT UNSIGNED, Primary Key, Auto Increment
- `machine_id`: BIGINT UNSIGNED, Foreign Key to `machine.id`, Not Null
- `batch_code`: VARCHAR(100), Not Null
- `status`: VARCHAR(20), Not Null; one of `RUNNING`, `PAUSED`, `STOPPED`, or `CLOSED`
- `opened_at`: DATETIME(6), Not Null
- `closed_at`: DATETIME(6), Nullable
- `updated_at`: DATETIME(6), Not Null

Set `opened_at` when a batch is created and refresh it each time its status transitions to `RUNNING`. Keep closed batches as history. Enforce that a machine has at most one active batch in the application or with a database mechanism appropriate to the chosen MySQL version.

### Table: file_processing_job
- `id`: BIGINT UNSIGNED, Primary Key, Auto Increment
- `machine_id`: BIGINT UNSIGNED, Foreign Key to `machine.id`, Not Null
- `batch_id`: BIGINT UNSIGNED, Foreign Key to `machine_batch.id`, Nullable
- `conversion_format_id`: BIGINT UNSIGNED, Foreign Key to `conversion_format.id`, Not Null
- `source_path`: VARCHAR(1024), Not Null
- `source_fingerprint`: VARCHAR(255), Not Null
- `idempotency_key`: VARCHAR(255), Unique, Not Null
- `output_path`: VARCHAR(1024), Nullable
- `status`: VARCHAR(20), Not Null
- `attempt_count`: INT UNSIGNED, Not Null, Default `0`
- `created_at`: DATETIME(6), Not Null
- `updated_at`: DATETIME(6), Not Null
- `started_at`: DATETIME(6), Nullable
- `completed_at`: DATETIME(6), Nullable
- `error_summary`: TEXT, Nullable

Suggested statuses are `QUEUED`, `PROCESSING`, `SUCCEEDED`, and `FAILED`. Define the fingerprint algorithm and idempotency-key format in the application contract; include the conversion-format version in the key when intentional reprocessing with a new version must be possible.

### Table: file_processing_event (optional)
- `id`: BIGINT UNSIGNED, Primary Key, Auto Increment
- `job_id`: BIGINT UNSIGNED, Foreign Key to `file_processing_job.id`, Not Null
- `event_type`: VARCHAR(50), Not Null
- `occurred_at`: DATETIME(6), Not Null
- `details`: JSON, Nullable

Use this append-only table only if a full processing-event audit is required. The job row remains the authoritative record of the current status.

### Tables: reference catalogs

The architecture names `fiche`, `color`, `profile`, and `hardware` as fixed reference catalogs, but does not define their columns or relationships. Define their fields and foreign keys after the catalog data and business relationships are confirmed; do not infer them from the table names.

## Relationships and indexes

- One `production_site` has many `machine` rows.
- Each `machine` references one `conversion_format` version and can have many `machine_batch` rows over time.
- Each machine has at most one current `machine_rotation_config` and one `machine_directory_config` under the proposed unique `machine_id` constraints.
- A `machine_batch` can have many `file_processing_job` rows; a job may have no batch if it has not yet been associated with the active batch.
- A `conversion_format` version can be referenced by many machines and jobs.
- A `file_processing_job` can have many `file_processing_event` rows if the optional event table is used.
- Add indexes to foreign-key columns and to fields used to claim/search jobs, such as `status` and `created_at`. Keep the unique constraints shown above.

The schema is a conventional starting point for this file-processing workflow: a normalized relational model with explicit ownership, durable jobs, and a traceable format version. It is not yet a final physical schema because the rotation-field types, catalog structure, batch-code rules, and exact uniqueness rules still need confirmation.

In the diagram, rotation settings are shown as generic strings only to keep the relationships visible; their actual types remain to be confirmed. The catalog entities are placeholders because their columns are not specified in the architecture.

<!-- mermaid-checked: every attribute is `<type> <name> [<key>] ["<description>"]` with at most one of PK/FK/UK, no \n in descriptions, no {} in descriptions, every relationship label is double-quoted -->
```mermaid
erDiagram
  PRODUCTION_SITE ||--o{ MACHINE : "contains"
  CONVERSION_FORMAT ||--o{ MACHINE : "selected by"
  MACHINE ||--o| MACHINE_ROTATION_CONFIG : "has rotation settings"
  MACHINE ||--o| MACHINE_DIRECTORY_CONFIG : "has directory settings"
  MACHINE ||--o{ MACHINE_BATCH : "has batches"
  MACHINE ||--o{ FILE_PROCESSING_JOB : "owns jobs"
  MACHINE_BATCH o|--o{ FILE_PROCESSING_JOB : "groups jobs"
  CONVERSION_FORMAT ||--o{ FILE_PROCESSING_JOB : "used by"
  FILE_PROCESSING_JOB ||--o{ FILE_PROCESSING_EVENT : "records events"
  PRODUCTION_SITE {
    bigint id PK
    string name
    string address
    boolean enabled
    datetime created_at
    datetime updated_at
  }
  MACHINE {
    bigint id PK
    bigint production_site_id FK
    bigint conversion_format_id FK
    string name
    string initial_batch_code
    boolean enabled
    datetime created_at
    datetime updated_at
  }
  MACHINE_ROTATION_CONFIG {
    bigint id PK
    bigint machine_id FK
    string traverse
    string meneau
    string side_3
    string side_4
    string f1
    string f2
    string f4
    string output_code
    string processing_condition
  }
  MACHINE_DIRECTORY_CONFIG {
    bigint id PK
    bigint machine_id FK
    string watch_directory
    string generation_directory
    boolean enabled
    datetime last_scan_at
    datetime updated_at
  }
  CONVERSION_FORMAT {
    bigint id PK
    string format_key
    string name
    int version
    string input_extension
    string output_extension
    string handler_key
    string handler_version
    json settings_json
    boolean enabled
    datetime created_at
  }
  MACHINE_BATCH {
    bigint id PK
    bigint machine_id FK
    string batch_code
    string status
    datetime opened_at
    datetime closed_at
    datetime updated_at
  }
  FILE_PROCESSING_JOB {
    bigint id PK
    bigint machine_id FK
    bigint batch_id FK
    bigint conversion_format_id FK
    string source_path
    string source_fingerprint
    string idempotency_key
    string output_path
    string status
    int attempt_count
    datetime created_at
    datetime updated_at
    datetime started_at
    datetime completed_at
    string error_summary
  }
  FILE_PROCESSING_EVENT {
    bigint id PK
    bigint job_id FK
    string event_type
    datetime occurred_at
    json details
  }
  FICHE {
    bigint id PK
  }
  COLOR {
    bigint id PK
  }
  PROFILE {
    bigint id PK
  }
  HARDWARE {
    bigint id PK
  }
```
