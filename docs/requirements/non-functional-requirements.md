
# StreamPOS - Non-Functional Requirements

## 1. Security

- NFR-001: The system shall enforce role-based access control.
- NFR-002: Passwords and employee PINs shall be securely hashed.
- NFR-003: API endpoints shall require appropriate authorization.
- NFR-004: Sensitive credentials shall be stored in environment variables.
- NFR-005: Passwords, API keys and payment card numbers shall not be stored in GitHub.
- NFR-006: Application communication shall use HTTPS outside local development.
- NFR-007: The system shall validate user inputs and uploaded data.

## 2. Performance

- NFR-008: Common online API requests should respond within two seconds under the agreed normal workload.
- NFR-009: Cached product searches and barcode lookups shall provide fast responses.
- NFR-010: The system shall support efficient database queries and pagination.
- NFR-011: The cashier interface shall remain responsive during synchronization.

## 3. Reliability

- NFR-012: The system shall preserve pending offline transactions.
- NFR-013: The system shall prevent duplicate transaction processing.
- NFR-014: Sales and inventory updates shall maintain transactional consistency.
- NFR-015: The system shall support recovery from synchronization failures.

## 4. Offline Availability

- NFR-016: An already authorized cashier shall be able to continue billing during temporary network interruptions.
- NFR-017: Cached resources shall support offline POS access.
- NFR-018: Pending transactions shall synchronize after connectivity is restored.
- NFR-019: The system shall display synchronization failures and pending transaction counts.

## 5. Usability

- NFR-020: The application shall provide a simple and intuitive interface.
- NFR-021: The application shall support desktop, tablet and mobile browsers.
- NFR-022: The UI shall use a modern glassmorphism-inspired design.
- NFR-023: The interface shall provide readable text, accessible contrast and keyboard navigation.
- NFR-024: Error messages shall clearly explain problems.

## 6. Maintainability

- NFR-025: The system shall follow modular monolithic architecture.
- NFR-026: Backend modules shall follow layered architecture.
- NFR-027: The codebase shall follow consistent naming and coding standards.
- NFR-028: APIs and database migrations shall be documented.
- NFR-029: The system shall support automated testing.

## 7. Scalability

- NFR-030: The system shall support increasing product, employee and transaction records.
- NFR-031: Module boundaries shall support future business expansion.
- NFR-032: Database indexes shall support efficient transaction retrieval.

## 8. Data Recovery

- NFR-033: The system shall support central database backup and restoration.
- NFR-034: Pending offline transactions shall survive normal browser restarts.
- NFR-035: The system shall warn users about unsynchronized transactions.

## 9. Portability

- NFR-036: The application shall support modern web browsers.
- NFR-037: Docker shall support reproducible application setup.
- NFR-038: Installation and configuration steps shall be documented.

## 10. Testing and Quality

- NFR-039: The backend shall support unit and integration testing.
- NFR-040: Critical workflows shall support end-to-end testing.
- NFR-041: Service-layer test coverage shall target at least 70%.
- NFR-042: GitHub Actions shall automate build and test checks.

## Requirement Status

These are proposed quality requirements.
Performance targets and operating limits will be validated
during development and testing.
