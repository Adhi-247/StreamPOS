
# StreamPOS - REST API Design

## 1. API Overview

StreamPOS uses REST APIs to communicate between
the Next.js frontend and Spring Boot backend.

API Format: JSON
Authentication: JWT
Authorization: Role-Based Access Control
API Version: v1

Development Base URL:

http://localhost:8080/api/v1

Production communication shall use HTTPS.

## 2. HTTP Methods

| Method | Purpose |
|---|---|
| GET | Retrieve data |
| POST | Create records or execute actions |
| PUT | Replace or update records |
| PATCH | Partially update records |
| DELETE | Remove records where permitted |

Financial records shall use controlled reversals
instead of permanent deletion.

## 3. Authentication APIs

| Method | Endpoint | Access |
|---|---|---|
| POST | /auth/login | Assigned users |
| POST | /auth/logout | Authenticated users |
| POST | /auth/refresh | Valid refresh session |
| GET | /auth/me | Authenticated users |
| POST | /auth/change-password | Authenticated users |

Public registration shall not be supported.

## 4. User Management APIs

| Method | Endpoint | Access |
|---|---|---|
| POST | /users/managers | Owner |
| GET | /users/managers | Owner |
| PATCH | /users/managers/{id} | Owner |
| POST | /users/cashiers | Manager |
| GET | /users/cashiers | Owner, Manager |
| PATCH | /users/cashiers/{id} | Authorized Manager |
| PATCH | /users/{id}/status | Authorized administrator |

Managers shall manage only their assigned Cashiers.

## 5. Product Management APIs

| Method | Endpoint | Access |
|---|---|---|
| GET | /products | Authorized users |
| GET | /products/{id} | Authorized users |
| GET | /products/barcode/{barcode} | Cashier, Manager |
| POST | /products | Manager |
| PUT | /products/{id} | Manager |
| PATCH | /products/{id}/status | Manager |

Cashier responses shall contain only permitted
product catalog information.

## 6. Category and Supplier APIs

| Method | Endpoint | Access |
|---|---|---|
| GET | /categories | Authorized users |
| POST | /categories | Manager |
| PUT | /categories/{id} | Manager |
| GET | /suppliers | Owner, Manager |
| POST | /suppliers | Manager |
| PUT | /suppliers/{id} | Manager |

## 7. Inventory APIs

| Method | Endpoint | Access |
|---|---|---|
| GET | /inventory | Owner, Manager |
| GET | /inventory/low-stock | Owner, Manager |
| POST | /stock/movements | Manager |
| GET | /stock/movements | Owner, Manager |
| GET | /stock/movements/{productId} | Owner, Manager |

Stock movements shall be auditable.

## 8. POS and Sales APIs

| Method | Endpoint | Access |
|---|---|---|
| POST | /sales | Cashier |
| GET | /sales | Authorized users |
| GET | /sales/{id} | Authorized users |
| GET | /sales/{id}/receipt | Authorized users |

Cashiers shall access only permitted transaction records.

Sales and inventory changes shall be processed
within a database transaction.

## 9. Refund APIs

| Method | Endpoint | Access |
|---|---|---|
| POST | /refunds | Cashier |
| GET | /refunds | Owner, Manager |
| PATCH | /refunds/{id}/approve | Manager |
| PATCH | /refunds/{id}/reject | Manager |

Refunds shall reference original sale records.

## 10. Barcode Scanner Pairing APIs

| Method | Endpoint | Access |
|---|---|---|
| POST | /scanner/pairing | Cashier |
| POST | /scanner/pairing/{id}/connect | Authorized paired device |
| POST | /scanner/pairing/{id}/scan | Authorized paired device |
| DELETE | /scanner/pairing/{id} | Authorized Cashier |

Pairing sessions shall be temporary, securely authorized
and restricted to an active register and cart.

A WebSocket or polling mechanism may deliver scan events
to the paired desktop POS.

## 11. Offline Synchronization APIs

| Method | Endpoint | Access |
|---|---|---|
| POST | /sync/operations | Authorized Cashier |
| GET | /sync/changes | Authorized users |
| GET | /sync/conflicts | Manager |
| POST | /sync/conflicts/{id}/resolve | Manager |

Example:

GET /sync/changes?cursor=123

The synchronization service shall use the same sales
business logic as connected checkout.

Unique operation IDs and client sale IDs shall
prevent duplicate transaction processing.

## 12. Employee Management APIs

| Method | Endpoint | Access |
|---|---|---|
| GET | /employees | Owner, Manager |
| GET | /employees/{id} | Authorized users |
| POST | /employees | Manager |
| PUT | /employees/{id} | Manager |
| GET | /employees/me | Authenticated employee |

## 13. Attendance and Shift APIs

| Method | Endpoint | Access |
|---|---|---|
| POST | /attendance/clock-in | Authorized employee |
| POST | /attendance/clock-out | Authorized employee |
| GET | /attendance | Owner, Manager |
| GET | /attendance/me | Authenticated employee |
| POST | /shifts/open | Cashier |
| POST | /shifts/{id}/close | Cashier |
| GET | /shifts | Owner, Manager |
| GET | /shifts/current | Cashier |

Opening and closing cashier attendance shall be
coordinated with the corresponding till shift.

## 14. Leave and Roster APIs

| Method | Endpoint | Access |
|---|---|---|
| POST | /leave/requests | Authenticated employee |
| GET | /leave/requests | Manager |
| GET | /leave/requests/me | Authenticated employee |
| PATCH | /leave/requests/{id}/approve | Manager |
| PATCH | /leave/requests/{id}/reject | Manager |
| GET | /leave/balances/me | Authenticated employee |
| POST | /roster | Manager |
| GET | /roster | Authorized users |
| PUT | /roster/{id} | Manager |

Users shall only access roster and leave information
according to their permissions.

## 15. Payroll APIs

| Method | Endpoint | Access |
|---|---|---|
| POST | /payroll/runs | Manager |
| GET | /payroll/runs | Owner, Manager |
| GET | /payroll/runs/{id} | Owner, Manager |
| POST | /payroll/runs/{id}/calculate | Manager |
| PATCH | /payroll/runs/{id}/approve | Owner |
| GET | /payroll/payslips/me | Authenticated employee |
| GET | /payroll/payslips/{id}/pdf | Authorized users |

Approved payroll records shall not be silently modified.

## 16. Reports and Analytics APIs

| Method | Endpoint | Access |
|---|---|---|
| GET | /reports/dashboard | Owner |
| GET | /reports/sales | Owner, Manager |
| GET | /reports/profit | Owner |
| GET | /reports/best-sellers | Owner, Manager |
| GET | /reports/inventory | Owner, Manager |
| GET | /reports/employee-performance | Owner, Manager |
| GET | /reports/roster-suggestions | Owner, Manager |

## 17. Audit and Health APIs

| Method | Endpoint | Access |
|---|---|---|
| GET | /audit/logs | Authorized Owner, Manager |
| GET | /health | Public minimal status |

Health responses shall not expose database credentials,
configuration secrets or internal error details.

## 18. Example Sale Request

POST /api/v1/sales

```json
{
  "clientSaleId": "550e8400-e29b-41d4-a716-446655440001",
  "operationId": "550e8400-e29b-41d4-a716-446655440002",
  "shiftId": "550e8400-e29b-41d4-a716-446655440003",
  "items": [
    {
      "productId": "550e8400-e29b-41d4-a716-446655440004",
      "quantity": 2,
      "unitPrice": 250.00,
      "priceVersion": 1
    }
  ],
  "discount": 0.00,
  "payments": [
    {
      "method": "CASH",
      "amount": 500.00
    }
  ]
}
```

The backend shall validate prices, quantities,
permissions, payment amounts and transaction totals.

## 19. Example API Response

```json
{
  "success": true,
  "message": "Sale recorded successfully",
  "data": {
    "saleId": "550e8400-e29b-41d4-a716-446655440005",
    "status": "COMPLETED",
    "total": 500.00
  }
}
```

## 20. HTTP Status Codes

| Code | Meaning |
|---|---|
| 200 | Successful request |
| 201 | Resource created |
| 204 | Successful response without content |
| 400 | Invalid request |
| 401 | Unauthenticated |
| 403 | Forbidden |
| 404 | Resource not found |
| 409 | Data conflict |
| 422 | Validation failure |
| 429 | Too many requests |
| 500 | Internal server error |

## 21. API Security

- JWT authentication
- Server-side role validation
- Resource ownership verification
- Input validation
- DTO-based request and response mapping
- Secure session and token management
- Rate limiting
- Restricted CORS configuration
- CSRF protection when using cookie-based authentication
- Centralized exception handling
- Audit logging

## 22. API Documentation and Testing

API documentation:

- OpenAPI
- Swagger UI

API testing:

- Postman
- Unit testing
- Integration testing
- Authorization testing

## Status

Proposed API design.

Endpoint contracts, permissions and response formats
will be validated and refined during implementation.
