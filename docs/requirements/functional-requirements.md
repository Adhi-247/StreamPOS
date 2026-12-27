
# StreamPOS - Functional Requirements

## 1. Authentication and Authorization

- FR-001: The system shall allow registered users to log in securely.
- FR-002: The system shall support JWT-based authentication.
- FR-003: The system shall support Owner, Manager and Cashier roles.
- FR-004: The system shall prevent public user registration.
- FR-005: The system shall restrict access according to user permissions.
- FR-006: The system shall support secure logout and password changes.

## 2. User Management

- FR-007: The Owner shall be able to create and manage Manager accounts.
- FR-008: Managers shall be able to create and manage assigned Cashier accounts.
- FR-009: Authorized users shall be able to activate or deactivate accounts.
- FR-010: Users shall be able to view their own profiles.

## 3. Product Management

- FR-011: Managers shall be able to add, update and deactivate products.
- FR-012: Managers shall be able to manage product categories.
- FR-013: Managers shall be able to manage suppliers.
- FR-014: The system shall support unique product barcodes.
- FR-015: The system shall support product search by name and barcode.
- FR-016: The system shall maintain product selling prices and cost prices.

## 4. Inventory Management

- FR-017: Managers shall be able to record stock-in and stock-out transactions.
- FR-018: The system shall update inventory after completed sales.
- FR-019: The system shall generate low-stock alerts.
- FR-020: The system shall maintain inventory movement history.
- FR-021: The system shall record authorized stock adjustments.

## 5. Point of Sale

- FR-022: Cashiers shall be able to add products to a shopping cart.
- FR-023: Cashiers shall be able to modify quantities and remove products.
- FR-024: The system shall calculate subtotals, authorized discounts and totals.
- FR-025: The system shall record cash and externally confirmed card payments.
- FR-026: The system shall calculate cash change.
- FR-027: The system shall generate printable sales receipts.
- FR-028: The system shall maintain sales transaction history.
- FR-029: Managers shall be able to approve refunds.

## 6. Barcode Scanning

- FR-030: The system shall support smartphone camera barcode scanning.
- FR-031: The system shall support USB keyboard-style barcode scanners.
- FR-032: Recognized barcodes shall add matching products to the active cart.
- FR-033: The system shall support secure phone-to-desktop scanner pairing.
- FR-034: The system shall notify cashiers when a barcode is not recognized.
- FR-035: The system shall prevent unintended duplicate scans.

## 7. Offline Billing and Synchronization

- FR-036: The system shall cache permitted product data using IndexedDB.
- FR-037: Cashiers shall be able to continue billing offline within an authorized shift.
- FR-038: The system shall store pending sales locally.
- FR-039: The system shall synchronize pending sales when connectivity returns.
- FR-040: The system shall prevent duplicate server-side transaction processing.
- FR-041: The system shall display connectivity and synchronization status.
- FR-042: The system shall support synchronization retries and conflict handling.
- FR-043: Same-device barcode scanning shall work offline using cached resources.
- FR-044: Pending sales shall remain stored until server acknowledgment.

## 8. Employee and Attendance Management

- FR-045: Managers shall be able to manage employee profiles.
- FR-046: Cashiers shall be able to clock in and clock out using authorized shift procedures.
- FR-047: The system shall record employee working hours.
- FR-048: The system shall record overtime and late attendance.
- FR-049: The system shall support opening and closing cashier shifts.
- FR-050: The system shall record opening cash and closing cash counts.
- FR-051: The system shall identify cash shortages and excesses.

## 9. Leave and Roster Management

- FR-052: Employees shall be able to submit leave requests.
- FR-053: Managers shall be able to approve or reject leave requests.
- FR-054: The system shall maintain employee leave balances.
- FR-055: Managers shall be able to create weekly employee rosters.
- FR-056: The system shall prevent scheduling conflicts with approved leave.

## 10. Payroll and Commission Management

- FR-057: Managers shall be able to configure employee salary information.
- FR-058: The system shall calculate sales commissions.
- FR-059: The system shall calculate overtime payments.
- FR-060: The system shall support configurable EPF and ETF calculations.
- FR-061: Managers shall be able to prepare monthly payroll.
- FR-062: The Owner shall be able to approve payroll.
- FR-063: The system shall generate PDF payslips.
- FR-064: The system shall maintain payroll history.

## 11. Reports and Analytics

- FR-065: The Owner shall be able to view business dashboard statistics.
- FR-066: The system shall generate daily and monthly sales reports.
- FR-067: The system shall calculate sales revenue and gross profit.
- FR-068: The system shall identify best-selling products.
- FR-069: The system shall display employee sales performance.
- FR-070: The system shall provide relevant inventory reports.
- FR-071: The system shall provide busy-hour roster suggestions.

## 12. Audit and System Administration

- FR-072: The system shall record sensitive business operations in audit logs.
- FR-073: The system shall record refund approvals and stock adjustments.
- FR-074: The system shall record payroll approvals.
- FR-075: Authorized users shall be able to review relevant audit records.

## Requirement Status

All requirements are proposed and subject to validation
through client interviews and instructor approval.
