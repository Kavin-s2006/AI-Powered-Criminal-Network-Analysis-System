# AI-Powered Criminal Network Analysis System — Java Modules

Spring Boot + MySQL starter backend implementing five modules:
1. Authentication (registration and password hashing; login endpoint)
2. Dashboard statistics
3. Network analysis (graph data and connected groups)
4. AI analysis (explainable recorded-connection indicators)
5. Case management (cases, persons, relationships)

## Requirements
- JDK 17+
- Maven 3.8+
- MySQL 8+

## Setup
1. Create database: `CREATE DATABASE criminal_network;`
2. Configure environment variables `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`.
3. Run: `mvn spring-boot:run`
4. API base URL: `http://localhost:8080`

Hibernate creates/updates tables on startup for this academic starter.

## Main API endpoints
- `POST /api/auth/register`
- `POST /api/auth/login`
- `GET /api/dashboard/summary`
- `GET /api/cases`, `POST /api/cases`
- `PATCH /api/cases/{id}/status?status=OPEN`
- `GET /api/persons`, `POST /api/persons`
- `GET /api/relationships`, `POST /api/relationships`
- `GET /api/network/graph`
- `GET /api/network/groups`
- `GET /api/ai/analyze`

## Example JSON
Register/login:
`{"username":"admin","password":"ChangeMe123"}`

Create case:
`{"title":"Sample investigation","referenceCode":"CASE-001","description":"Fictional academic sample"}`

Create person:
`{"displayName":"Person A","referenceCode":"P-001","notes":"Fictional demo record"}`

Create relationship:
`{"personAId":1,"personBId":2,"caseId":1,"relationshipType":"Documented association","sourceNote":"Fictional source reference"}`

## Important security notes
This is a development starter, not production-ready authentication. The login endpoint verifies BCrypt hashes but does not yet issue a secure session/JWT or enforce authorization on other endpoints. Add Spring Security, session/JWT handling, CSRF protections, rate limiting, audit logs, secret management, and HTTPS before deployment. Do not expose it to the public internet as-is.

The AI endpoint currently reports transparent graph-degree counts; it is not a trained ML model, a criminality score, or a prediction. Use only lawful, authorized data. Network association is not proof of wrongdoing; require human verification.
