## Step-by-step (run + test)

### 1) Database (PostgreSQL)
Create database:
```sql
CREATE DATABASE transport_db;

DROP TABLE IF EXISTS transport;

2) Configure application
Open: src/main/resources/application.properties

Set:

spring.application.name=transport-api
spring.datasource.url=jdbc:postgresql://localhost:5432/transport_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD

> Note: Password is not stored in GitHub. Create `src/main/resources/application-local.properties` and add:
``properties
spring.datasource.password=YOUR_PASSWORD

3) Run

Run: src/main/java/project_4/TransportApiApplication.java

4) Check in browser

Open:

http://localhost:8080/api/transports

5) CRUD tests (PowerShell)

POST (create):

$body = '{"type":"Bus","routeNumber":"10","capacity":50,"color":"Green"}'
Invoke-RestMethod -Uri "http://localhost:8080/api/transports" -Method Post -ContentType "application/json" -Body $body


GET (all):

Invoke-RestMethod -Uri "http://localhost:8080/api/transports" -Method Get


GET (by id) — replace ID with real id from POST response:

Invoke-RestMethod -Uri "http://localhost:8080/api/transports/ID" -Method Get


PUT (update) — replace ID:

$body = '{"type":"Bus","routeNumber":"10","capacity":60,"color":"Green"}'
Invoke-RestMethod -Uri "http://localhost:8080/api/transports/ID" -Method Put -ContentType "application/json" -Body $body


DELETE — replace ID:

Invoke-RestMethod -Uri "http://localhost:8080/api/transports/ID" -Method Delete