
# StreamPOS - Offline Synchronization Design

## 1. Overview

StreamPOS follows an offline-first approach that allows
an authorized cashier to continue billing during temporary
internet or backend connection failures.

The system uses:

- Supabase PostgreSQL as the central database
- IndexedDB as the local offline database
- Dexie.js for IndexedDB management
- Service Worker for offline application access
- Spring Boot REST API for synchronization

## 2. Online Preparation

Before offline billing becomes available:

1. Cashier logs in while connected.
2. Cashier opens an authorized shift.
3. The application downloads permitted product information.
4. Products, prices and inventory snapshots are cached.
5. Required POS resources are cached by the Service Worker.
6. The system confirms that local storage is available.
7. The application displays Ready for Offline.

First-time login and new shift authorization require
an active server connection.

## 3. Online Billing Workflow

1. Cashier scans or searches for products.
2. Products are added to the shopping cart.
3. The system calculates the transaction total.
4. Cashier records payment.
5. The sale and outbox entry are stored locally.
6. The transaction is submitted to the Spring Boot API.
7. The backend validates the transaction.
8. Sales, payments and stock movements are committed.
9. The server acknowledges the transaction.
10. The local transaction is marked as synchronized.

## 4. Offline Billing Workflow

When the server becomes unavailable:

1. The application displays Offline Mode.
2. Cashier searches or scans cached products.
3. Products are added to the cart.
4. The system calculates totals using cached prices.
5. Cashier records the payment.
6. A unique transaction ID is generated.
7. The sale and outbox entry are saved atomically.
8. Local inventory estimates are updated.
9. A printable receipt is generated.
10. The transaction remains pending synchronization.

Cashiers shall not receive a successful checkout confirmation
until the local transaction has been saved successfully.

Card payments require independent confirmation from an
authorized external card terminal.

## 5. Synchronization Architecture

```mermaid
flowchart TD
    A[Cashier Completes Sale]
    B[Generate Unique Transaction ID]
    C[Save Sale and Outbox to IndexedDB]
    D{Server Connection Available?}
    E[Keep Transaction Pending]
    F[Send Transaction to Spring Boot]
    G{Already Processed?}
    H[Return Existing Acknowledgment]
    I[Validate and Commit Sale]
    J[(Supabase PostgreSQL)]
    K[Mark Local Transaction Synced]
    L[Pull Latest Inventory and Product Updates]

    A --> B
    B --> C
    C --> D
    D -- No --> E
    E -- Reconnection --> D
    D -- Yes --> F
    F --> G
    G -- Yes --> H
    G -- No --> I
    I --> J
    J --> K
    H --> K
    K --> L
```

## 6. Local Synchronization Queue

The IndexedDB outbox shall maintain:

- operation_id
- client_sale_id
- register_id
- cashier_id
- shift_id
- operation_type
- payload
- local_sequence
- created_at
- retry_count
- synchronization_status

The payload shall include product IDs, quantities,
price snapshots, discounts and payment information.

No card numbers, passwords or PINs shall be stored.

## 7. Synchronization Status

| Status | Description |
|---|---|
| PENDING | Waiting for synchronization |
| SYNCING | Currently submitting to the server |
| SYNCED | Successfully acknowledged by the server |
| FAILED | Temporary failure that may be retried |
| CONFLICT | Requires authorized review |

Pending transactions shall not be deleted before
successful server acknowledgment.

## 8. Synchronization Triggers

Synchronization shall be attempted when:

- The application starts
- Internet connectivity returns
- The application becomes active
- A scheduled retry occurs
- The cashier selects Sync Now

The application shall verify actual API availability,
rather than relying only on browser network status.

Background synchronization may be used when supported,
but shall not be the only synchronization mechanism.

## 9. Duplicate Prevention

Every transaction and synchronization operation
shall have a unique UUID.

The backend shall:

1. Check the synchronization operation ID.
2. Check the unique client sale ID.
3. Validate the operation payload.
4. Process the transaction inside a database transaction.
5. Store the operation result atomically.
6. Return the original acknowledgment on safe retries.

An existing operation ID with a different payload
shall be flagged as a conflict.

## 10. Conflict Handling

| Conflict | Resolution |
|---|---|
| Duplicate transaction | Return existing acknowledgment |
| Network failure | Retain transaction and retry |
| Price changed while offline | Preserve original receipt and flag for review |
| Insufficient central stock | Retain paid-sale record for Manager reconciliation |
| Expired authentication | Require online re-authentication |
| Invalid transaction | Retain record and request authorized review |

Transactions shall never be silently discarded
or overwritten during synchronization.

## 11. Offline Product Scanning

The smartphone camera decoder, product list and barcode
indexes shall be cached for same-device offline scanning.

A recognized barcode shall add the matching product
to the current cart.

Phone-to-desktop scanning requires a reachable,
authorized communication relay.

If the connection is unavailable, the cashier shall use
local camera scanning, a USB scanner or manual search.

## 12. Offline Security Restrictions

- Offline billing is restricted to an existing authorized shift.
- Offline authorization shall have a bounded expiry.
- Account creation is unavailable offline.
- Payroll and administration are unavailable offline.
- Refund approvals require online authorization.
- Sensitive HR records shall not be cached.
- The server shall revalidate synchronized operations.

## 13. Recovery and Data Protection

- Pending transactions shall survive normal browser reloads.
- Failed synchronization attempts shall be retried safely.
- Interrupted SYNCING operations shall be recoverable.
- Browser storage availability shall be checked.
- The interface shall warn users about unsynchronized sales.
- Multiple tabs shall not process the same queue concurrently.

Browser storage is not a guaranteed permanent backup.

Clearing browser data, device failure or storage eviction
may cause unsynchronized records to be lost.

## 14. Offline Synchronization API

POST /api/v1/sync/operations

Purpose:
Submit queued operations for validation and processing.

GET /api/v1/sync/changes?cursor=...

Purpose:
Retrieve product, inventory and other permitted changes.

GET /api/v1/health

Purpose:
Check backend and database readiness without exposing
sensitive system details.

## 15. Testing Scenarios

- Complete a sale while online.
- Disconnect the network during billing.
- Complete a sale while offline.
- Scan a cached product offline.
- Refresh the POS while offline.
- Restore the network connection.
- Verify automatic synchronization.
- Retry an already processed transaction.
- Simulate a lost server acknowledgment.
- Simulate a changed product price.
- Verify inventory conflict handling.
- Test expired authorization.
- Verify no duplicate sales or stock reductions.

## Status

Proposed offline synchronization design.
Implementation and reliability tests are pending.
