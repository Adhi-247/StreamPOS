
# StreamPOS - System Architecture

## 1. Architecture Overview

StreamPOS uses an Offline-First Modular Monolithic
Architecture with a layered backend and a centralized
cloud database.

The architecture is designed to support reliable
retail operations with online and offline billing.

## 2. High-Level Architecture

```mermaid
flowchart TD
    O[Owner]
    M[Manager]
    C[Cashier]

    O --> FE
    M --> FE
    C --> FE

    FE[Next.js Web Application]
    FE <--> IDB[IndexedDB and Dexie.js]
    FE --> API[REST API and JWT]
    FE <--> SW[Service Worker]

    API --> BE[Spring Boot Modular Monolith]
    BE <--> DB[(Supabase PostgreSQL)]

    PHONE[Paired Phone Browser] --> RELAY[Authenticated Scanner Relay]
    RELAY --> BE
    BE --> FE
```

## 3. Frontend Architecture

Technology:

- Next.js
- React
- TypeScript
- Tailwind CSS
- Progressive Web App
- Service Worker
- IndexedDB
- Dexie.js

Responsibilities:

- Role-based user interfaces
- POS billing and cart management
- Product barcode scanning
- Offline data storage
- API communication
- Offline synchronization
- Dashboards and reporting interfaces

## 4. Backend Architecture

The backend uses modular monolithic architecture
with layered design.

```mermaid
flowchart TD
    A[REST Controller Layer]
    B[Service Layer]
    C[Repository Layer]
    D[(Supabase PostgreSQL)]

    A --> B
    B --> C
    C --> D
```

### Controller Layer

Handles REST API requests and responses.

### Service Layer

Handles business rules, validation, authorization
and transaction management.

### Repository Layer

Handles database operations using Spring Data JPA.

### Database Layer

Stores authoritative business records in
Supabase PostgreSQL.

## 5. Backend Modules

- Authentication and User Management
- Product and Inventory Management
- Point of Sale and Sales Management
- Refund Management
- Barcode Scanner Pairing
- Offline Synchronization
- Employee Management
- Attendance and Shift Management
- Leave and Roster Management
- Payroll and Commission Management
- Reports and Analytics
- Audit Logging

## 6. Database Architecture

### Online Database

Supabase PostgreSQL is the central source of truth.

### Offline Database

IndexedDB stores permitted cached product information,
local carts and pending transactions.

IndexedDB does not replace the central database.

## 7. Offline Synchronization

```mermaid
flowchart TD
    A[Cashier Completes Sale]
    B[Save to IndexedDB Outbox]
    C{API Available?}
    D[Send to Spring Boot API]
    E[Keep Pending Locally]
    F[Validate and Commit Transaction]
    G[(Supabase PostgreSQL)]
    H[Acknowledge and Mark Synced]

    A --> B
    B --> C
    C -- Yes --> D
    C -- No --> E
    E -- Reconnection --> D
    D --> F
    F --> G
    G --> H
```

Each sale shall have a unique transaction identifier.
The backend shall prevent duplicate processing.

Offline billing is limited to an already authorized
shift and cached product data.

## 8. Security Architecture

- Spring Security
- JWT authentication
- Role-based authorization
- Password and PIN hashing
- Server-side input validation
- Protected REST API endpoints
- Secure environment variables
- HTTPS communication
- Audit logging

No direct browser access to the database using
privileged database credentials is permitted.

## 9. Deployment Architecture

- GitHub for source code management
- GitHub Actions for continuous integration
- Docker Compose for reproducible local application setup
- Supabase PostgreSQL for central cloud data storage

External application hosting requires separate approval.

## 10. Architecture Justification

Modular monolithic architecture was selected because it:

- Reduces development complexity
- Supports consistent database transactions
- Simplifies testing and maintenance
- Supports clear business-module separation
- Is suitable for a small-to-medium retail system
- Allows future architectural expansion

## Status

Proposed architecture pending design review.
