# MySQL Database Design

This document records the Java entity mappings as the source of truth for tables that already have entities. Tables without corresponding entities remain proposals for later implementation.

## Tables

### Table: production_site
- `id`: BIGINT, Primary Key, Auto Increment
- `name`: VARCHAR(150), Not Null
- `address`: VARCHAR(255), Nullable
- `enabled`: BOOLEAN, Not Null; initialized to `TRUE` in Java
- `created_at`: DATETIME(6), Not Null
- `updated_at`: DATETIME(6), Not Null

### Table: machine
- `id`: BIGINT, Primary Key, Auto Increment
- `production_site_id`: BIGINT, Foreign Key to `production_site.id`, Not Null
- `conversion_format_id`: BIGINT, Foreign Key to `conversion_format.id`, Nullable
- `name`: VARCHAR(150), Not Null
- `initial_batch_number`: BIGINT, Not Null; initialized to `0` in Java and constrained to non-negative values by Java validation
- `enabled`: BOOLEAN, Not Null; initialized to `TRUE` in Java
- `created_at`: DATETIME(6), Not Null
- `updated_at`: DATETIME(6), Not Null

### Table: machine_rotation_config
- `id`: BIGINT, Primary Key, Auto Increment
- `machine_id`: BIGINT, Foreign Key to `machine.id`, Not Null; not unique
- `traverse`, `meneau`, `side_3`, `side_4`, `f1`, `f2`, `f4`: BOOLEAN, Nullable; initialized to `FALSE` in Java
- `output_code`: VARCHAR(5), Nullable
- `processing_condition`: VARCHAR(7), Nullable

### Table: machine_directory_config
- `id`: BIGINT, Primary Key, Auto Increment
- `machine_id`: BIGINT, Foreign Key to `machine.id`, Unique, Not Null
- `watch_directory`: VARCHAR(1024), Nullable
- `generation_directory`: VARCHAR(1024), Nullable
- `enabled`: BOOLEAN, Not Null; initialized to `TRUE` in Java
- `last_scan_at`: DATETIME(6), Nullable
- `updated_at`: DATETIME(6), Not Null

### Table: conversion_format
- `id`: BIGINT, Primary Key, Auto Increment
- `format_key`: VARCHAR(100), Not Null
- `name`: VARCHAR(150), Not Null
- `version`: INT, Not Null; constrained to at least `1` by Java validation
- `input_extension`: VARCHAR(20), Not Null
- `output_extension`: VARCHAR(20), Not Null
- `handler_key`: VARCHAR(150), Not Null
- `handler_version`: VARCHAR(50), Not Null
- `settings_json`: JSON, Not Null; initialized to an empty object (`{}`) in Java, not a database default
- `enabled`: BOOLEAN, Not Null; initialized to `TRUE` in Java
- `created_at`: DATETIME(6), Not Null
- Unique constraint: (`format_key`, `version`)

The entity exposes setters for format fields, so immutability is not enforced by the current model. If jobs need reproducible historical formats, the application should avoid changing rows already referenced by jobs or introduce an explicit versioning policy.
`format_key` identifies the logical format across versions; `handler_key` selects a Java handler and may be shared by multiple format rows. `handler_version` records the handler version expected by the configuration. The application must resolve `handler_key` through its registered handlers, not load arbitrary classes from the database.

### Table: machine_batch
- `id`: BIGINT, Primary Key, Auto Increment
- `machine_id`: BIGINT, Foreign Key to `machine.id`, Not Null
- `batch_number`: BIGINT, Nullable; initialized to `0` in Java and constrained to non-negative values by Java validation
- `status`: VARCHAR(20), Not Null; one of `RUNNING`, `PAUSED`, `STOPPED`, or `CLOSED`
- `opened_at`: DATETIME(6), Nullable; set when status changes to `RUNNING`
- `closed_at`: DATETIME(6), Nullable; set when status changes to `CLOSED`
- `updated_at`: DATETIME(6), Not Null

The Java default status is `PAUSED`. `opened_at` remains `NULL` until the batch transitions to `RUNNING`, and `closed_at` remains `NULL` until it transitions to `CLOSED`. The entity has no `created_at` column and does not enforce that only one batch per machine can be active.

### Table: file_processing_job
- `id`: BIGINT UNSIGNED, Primary Key, Auto Increment
- `machine_id`: BIGINT, Foreign Key to `machine.id`, Not Null
- `batch_id`: BIGINT, Foreign Key to `machine_batch.id`, Nullable
- `conversion_format_id`: BIGINT, Foreign Key to `conversion_format.id`, Not Null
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

This table is a proposal; no Java entity exists yet. Suggested statuses are `QUEUED`, `PROCESSING`, `SUCCEEDED`, and `FAILED`. Define the fingerprint algorithm and idempotency-key format in the application contract; include the conversion-format version in the key when intentional reprocessing with a new version must be possible.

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
- Each `machine` belongs to one `production_site`, may reference zero or one `conversion_format` version, and can have many `machine_batch` rows over time.
- A machine can have many `machine_rotation_config` rows; `machine_id` is not unique in that table. Each machine has at most one `machine_directory_config` because its `machine_id` is unique.
- A `machine_batch` can have many `file_processing_job` rows; a job may have no batch if it has not yet been associated with the active batch.
- A `conversion_format` version can be referenced by many machines and jobs.
- A `file_processing_job` can have many `file_processing_event` rows if the optional event table is used.
- Add indexes to foreign-key columns and to fields used to claim/search jobs, such as `status` and `created_at`. Keep the unique constraints shown above.

The tables with Java entities reflect their current mappings. The file-processing tables and reference catalogs remain proposed because they do not yet have corresponding entity classes.

Rotation-field types and string lengths reflect the Java entities; the business meaning and valid combinations of those fields still need confirmation. The catalog tables remain placeholders because their columns are not specified.

<!-- mermaid-checked: every attribute is `<type> <name> [<key>] ["<description>"]` with at most one of PK/FK/UK, no \n in descriptions, no {} in descriptions, every relationship label is double-quoted -->
```mermaid
erDiagram
  PRODUCTION_SITE ||--o{ MACHINE : "contains"
  CONVERSION_FORMAT o|--o{ MACHINE : "selected by"
  MACHINE ||--o{ MACHINE_ROTATION_CONFIG : "has rotation settings"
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
    bigint initial_batch_number
    boolean enabled
    datetime created_at
    datetime updated_at
  }
  MACHINE_ROTATION_CONFIG {
    bigint id PK
    bigint machine_id FK
    boolean traverse
    boolean meneau
    boolean side_3
    boolean side_4
    boolean f1
    boolean f2
    boolean f4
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
    bigint batch_number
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
