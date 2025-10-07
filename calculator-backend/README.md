# Calculator Backend (Spring Boot, Java 21)

Simple calculator backend exposing a single endpoint to perform basic arithmetic.

Requirements
- JDK 21
- Maven

Build

```powershell
mvn -v; mvn -DskipTests clean package
```

Run

```powershell
mvn spring-boot:run
```

API

POST /api/v1/calculate

Request JSON

```
{
  "operation": "add",
  "operand1": 5,
  "operand2": 3
}
```

Response JSON

```
{
  "result": 8.0
}
```

Error response (example)

```
HTTP 400
{
  "error": "Division by zero is not allowed"
}
```

Quick test (PowerShell)

```powershell
Invoke-RestMethod -Method POST -Uri http://localhost:8080/api/v1/calculate -Body (ConvertTo-Json @{operation='add'; operand1=5; operand2=3}) -ContentType 'application/json'
```

Copilot instruction (paste into Copilot or Copilot Chat):

"Create a Spring Boot backend Calculator application using Java 21 and Maven. Expose POST /api/v1/calculate that accepts JSON with fields operation (add|subtract|multiply|divide), operand1, operand2. Return JSON {result: number} or 400 with {error: string}. Validate inputs with jakarta validation, implement a CalculatorService for business logic, and add unit tests for service and a WebMvc test for the controller. Keep code minimal and idiomatic."
