
# StreamPOS - User Roles and Permissions

## User Hierarchy

Owner
  -> Manager
      -> Cashier

The system shall not provide public user registration.

## 1. Owner

### Responsibilities

- Create and manage Manager accounts
- Monitor business performance
- View sales and inventory reports
- View employee performance
- Review and approve payroll
- Review authorized audit records
- Manage business-level settings

## 2. Manager

### Responsibilities

- Create and manage assigned Cashier accounts
- Manage products, categories and suppliers
- Manage inventory and stock adjustments
- Manage employees and attendance
- Manage cashier shifts
- Approve refund requests
- Manage leave and rosters
- Prepare monthly payroll
- Review synchronization conflicts
- View operational reports

## 3. Cashier

### Responsibilities

- Log in using assigned credentials
- Open and close authorized shifts
- Clock in and clock out
- Search and scan products
- Process customer sales
- Record authorized payment methods
- Print receipts
- Continue authorized offline billing
- Submit refund requests
- View permitted personal records

### Restrictions

- Cannot create accounts or self-register
- Cannot manage other Cashiers
- Cannot access payroll administration
- Cannot edit product prices or inventory records
- Cannot approve refunds
- Cannot access Owner or Manager dashboards
- Cannot access another employee's private records

## Permission Matrix

| Function | Owner | Manager | Cashier |
|---|---|---|---|
| Create Managers | Yes | No | No |
| Create Cashiers | No | Yes | No |
| View Inventory | Yes | Yes | Yes - catalog only |
| Manage Products | No | Yes | No |
| Manage Inventory | No | Yes | No |
| Process Sales | No | No | Yes |
| Scan Products | No | No | Yes |
| Approve Refunds | No | Yes | No |
| Request Refunds | No | No | Yes |
| Manage Employees | View | Yes | No |
| Manage Roster | View | Yes | No |
| Prepare Payroll | No | Yes | No |
| Approve Payroll | Yes | No | No |
| View Business Analytics | Yes | Operational only | No |
| View Audit Logs | Yes | Authorized records | No |

## Security Rules

- Permissions shall be enforced by the Spring Boot backend.
- Frontend route protection shall supplement API authorization.
- The Owner account shall be securely initialized.
- Managers and Cashiers shall receive assigned credentials.
- Camera pairing shall not create an additional user role.

## Status

Proposed permission matrix pending instructor and
client approval.
