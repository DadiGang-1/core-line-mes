# MySQL Database Design

### Table: xxx

```mermaid
erDiagram
  USER ||--o{ SUBSCRIPTION : has
  USER {
    string id PK
    string email UK "Used for login"
    string country
  }
  SUBSCRIPTION {
    string id PK
    string userId FK
    string planId FK
    date startedAt
    bool autoRenew
  }
```
