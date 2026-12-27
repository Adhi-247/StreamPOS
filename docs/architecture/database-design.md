
# StreamPOS - Database Design

## 1. Database Overview

StreamPOS uses two database technologies:

- Online Database: Supabase PostgreSQL
- Offline Database: IndexedDB with Dexie.js

Supabase PostgreSQL is the central source of truth.
IndexedDB provides local caching and offline transaction storage.

The initial database design supports a single retail store,
with future expansion possible.

## 2. Database Design Principles

- Relational database structure
- Normalized tables
- UUID primary keys for business records
- Foreign key relationships
- Unique constraints
- Transactional consistency
- Indexed search fields
- Audit logging
- Secure credential storage

## 3. Authentication and Employee Tables

| Table | Main Attributes |
|---|---|
| users | id, username, email, password_hash, role, status, created_by, manager_id |
| employees | id, user_id, employee_code, full_name, contact_number, employment_status |
| registers | id, register_code, name, status |

Supported roles:

- OWNER
- MANAGER
- CASHIER

User passwords and employee PINs shall never be stored
as plaintext.

## 4. Product and Inventory Tables

| Table | Main Attributes |
|---|---|
| categories | id, name, description |
| suppliers | id, name, contact_number, email |
| products | id, category_id, supplier_id, name, barcode, cost_price, selling_price, version, status |
| inventory_balances | id, product_id, quantity, reorder_level |
| stock_movements | id, product_id, quantity_delta, movement_type, reference_id, created_by, created_at |

## 5. Sales and Payment Tables

| Table | Main Attributes |
|---|---|
| sales | id, client_sale_id, shift_id, cashier_id, subtotal, discount, total, status, sold_at |
| sale_items | id, sale_id, product_id, quantity, unit_price, unit_cost, discount, line_total |
| payments | id, sale_id, method, amount, external_reference |
| refunds | id, sale_id, requested_by, approved_by, amount, reason, status |
| refund_items | id, refund_id, sale_item_id, quantity, amount |

Sales shall retain price and cost snapshots.
Card numbers and security codes shall never be stored.

## 6. Attendance and Shift Tables

| Table | Main Attributes |
|---|---|
| attendance | id, employee_id, clock_in, clock_out, status |
| shifts | id, employee_id, register_id, attendance_id, opening_cash, closing_cash, expected_cash, cash_difference, opened_at, closed_at, status |

## 7. Leave and Roster Tables

| Table | Main Attributes |
|---|---|
| leave_requests | id, employee_id, leave_type, start_date, end_date, reason, status, approved_by |
| leave_balances | id, employee_id, leave_type, year, allocated_days, remaining_days |
| roster_entries | id, employee_id, scheduled_start, scheduled_end, status |
| overtime_records | id, employee_id, attendance_id, approved_minutes, approved_by |

## 8. Payroll and Commission Tables

| Table | Main Attributes |
|---|---|
| salary_settings | id, employee_id, basic_salary, overtime_rate, commission_rate, effective_from |
| payroll_rates | id, employee_epf_rate, employer_epf_rate, employer_etf_rate, effective_from |
| payroll_runs | id, period_start, period_end, prepared_by, approved_by, status |
| payroll_items | id, payroll_run_id, employee_id, basic_salary, overtime_pay, commission, gross_salary, employee_epf, employer_epf, employer_etf, deductions, net_salary |
| payslips | id, payroll_item_id, generated_at, document_reference |

Payroll calculations shall preserve applicable rate
and salary snapshots.

Statutory rates and calculation rules shall be validated
before implementing real payroll calculations.

## 9. Synchronization and Audit Tables

| Table | Main Attributes |
|---|---|
| sync_operations | id, operation_id, payload_hash, register_id, status, result_reference, processed_at |
| sync_conflicts | id, operation_id, reason, status, resolved_by, resolved_at |
| change_log | id, entity_type, entity_id, operation_type, version, created_at |
| audit_logs | id, user_id, action, entity_type, entity_id, created_at |

Phone pairing sessions shall be temporary and scoped
to an authorized cashier, register, shift and cart.
Pairing credentials shall expire and be revocable.

## 10. Entity Relationship Diagram - POS and Inventory

```mermaid
erDiagram
    USERS ||--o{ STOCK_MOVEMENTS : records
    USERS ||--o{ SALES : processes
    USERS ||--o| EMPLOYEES : has_profile

    CATEGORIES ||--o{ PRODUCTS : contains
    SUPPLIERS o|--o{ PRODUCTS : supplies

    PRODUCTS ||--|| INVENTORY_BALANCES : has
    PRODUCTS ||--o{ STOCK_MOVEMENTS : tracks

    EMPLOYEES ||--o{ SHIFTS : works
    REGISTERS ||--o{ SHIFTS : hosts

    SHIFTS ||--o{ SALES : contains
    SALES ||--|{ SALE_ITEMS : includes
    PRODUCTS ||--o{ SALE_ITEMS : identifies

    SALES ||--o{ PAYMENTS : receives
    SALES ||--o{ REFUNDS : permits
    REFUNDS ||--|{ REFUND_ITEMS : includes
    SALE_ITEMS ||--o{ REFUND_ITEMS : references
```

## 11. Entity Relationship Diagram - HR and Payroll

```mermaid
erDiagram
    USERS ||--o| EMPLOYEES : has_profile

    EMPLOYEES ||--o{ ATTENDANCE : records
    EMPLOYEES ||--o{ SHIFTS : works
    ATTENDANCE o|--o| SHIFTS : links

    EMPLOYEES ||--o{ LEAVE_REQUESTS : submits
    EMPLOYEES ||--o{ LEAVE_BALANCES : maintains
    EMPLOYEES ||--o{ ROSTER_ENTRIES : receives
    EMPLOYEES ||--o{ OVERTIME_RECORDS : earns
    ATTENDANCE ||--o{ OVERTIME_RECORDS : supports

    EMPLOYEES ||--o{ SALARY_SETTINGS : has
    EMPLOYEES ||--o{ PAYROLL_ITEMS : receives

    PAYROLL_RUNS ||--o{ PAYROLL_ITEMS : contains
    PAYROLL_ITEMS ||--o| PAYSLIPS : generates
```

## 12. Entity Relationship Diagram - Synchronization

```mermaid
erDiagram
    REGISTERS ||--o{ SYNC_OPERATIONS : submits
    SYNC_OPERATIONS ||--o{ SYNC_CONFLICTS : produces
    USERS ||--o{ AUDIT_LOGS : generates
```

## 13. Offline IndexedDB Stores

| Object Store | Purpose |
|---|---|
| products | Cached products, barcodes and prices |
| categories | Cached product categories |
| inventory | Local stock estimates |
| shift_context | Authorized cashier shift information |
| carts | Current shopping cart |
| local_sales | Locally completed sales |
| outbox | Pending synchronization operations |
| sync_metadata | Last synchronization cursor and status |

Sensitive employee records, passwords and card details
shall not be cached in IndexedDB.

## 14. Database Integrity Rules

- Product barcodes must be unique and stored as strings.
- Every sale must have a unique client-generated ID.
- Every synchronization operation must have a unique operation ID.
- Sales, sale items, payments and stock movements shall be committed atomically.
- Inventory changes shall be recorded in the stock movement history.
- Refund quantities shall not exceed original sale quantities.
- An employee shall not have multiple conflicting active shifts.
- Approved payroll records shall not be silently modified.
- Approved leave shall prevent conflicting roster assignments.
- Unsynchronized sales shall remain available for retry.

## 15. Data Types and Indexes

- UUID: Primary and foreign keys
- NUMERIC: Currency and financial amounts
- INTEGER or NUMERIC: Product quantities as required
- VARCHAR: Names, barcodes and status values
- TIMESTAMPTZ: Transaction and attendance timestamps
- BOOLEAN: True or false flags

Indexes shall be created for:

- Product barcodes
- Product names
- User email and username
- Employee codes
- Sale dates
- Foreign key lookup columns
- Synchronization operation IDs

## 16. Database Migration Strategy

Flyway shall manage version-controlled PostgreSQL migrations.

Database tables will be introduced module by module
instead of creating the entire database manually.

## Status

Initial database design.
Final schema and relationships will be validated
during detailed design and implementation.
