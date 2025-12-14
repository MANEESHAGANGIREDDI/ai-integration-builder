# AI-Generated Integration Builder (Prototype)

## Overview
This project is a Spring Boot prototype that demonstrates how AI-generated
integrations can be built to fetch user data from third-party SaaS applications
like Calendly.

The system is designed with a product mindset to support:
- Dynamic API configuration
- Generic API calling
- Safe execution
- Easy extension to other SaaS tools

---

## Tech Stack
- Java 21
- Spring Boot 3.x
- Spring Web
- Spring Data JPA
- H2 In-Memory Database
- Maven

---

## Architecture
- **GenericApiService**: Single reusable service to call any external API
- **CalendlyService**: Integration-specific service
- **ExternalApiConfig**: Stores API endpoint and auth configuration
- **TempUser**: Temporary storage for fetched users
- **REST Controller**: Exposes APIs to trigger integrations

---

## Supported Integration
### Calendly
- Endpoint: `/api/users/calendly`
- Fetches user data from Calendly API
- Handles authentication errors gracefully
- Stores fetched users in a temporary table

> Note: Actual OAuth token is not included for security reasons.

---

## Error Handling & Logging
- Graceful handling of 4xx/5xx errors
- Centralized logging for API calls and failures

---

## Pagination Strategy
Calendly APIs support pagination using `page_token`.
The generic API client can be extended to:
- Read `next_page_token`
- Loop until no more pages are available
- Fetch complete datasets safely

---

## Dynamic Configuration
All external API details (base URL, endpoints, auth type) are designed
to be stored in the database (`external_api_config`), allowing new
integrations without redeploying the application.

---

## Safeguards
- Sandbox-first execution
- Read-only access by default
- Encrypted storage for API credentials
- Approval workflow before production execution

---

## How to Run
1. Clone the repository
2. Run the Spring Boot application
3. Access API:
