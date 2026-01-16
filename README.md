# Rewards API (Spring Boot)

A retailer offers a rewards program to customers. This API calculates **monthly** and **total** points per customer, across any date range, using the rules:

- **2 points** for every dollar spent **over \$100** (per transaction)
- **1 point** for every dollar spent **between \$50 and \$100** (per transaction)
- Example: `$120` → `2×20 + 1×50 = 90 points`

> Points are calculated using **whole dollars only** (floor), e.g., `$120.75` is treated as `$120`.

## Features

- **RESTful endpoints**
- **Dynamic month grouping** (no months hard-coded)
- **Made-up dataset** via H2 `data.sql`
- **Unit & integration tests** including negative scenarios
- **Global exception handling** with structured error payloads
- **JavaDocs** at class and method levels
- Clean, formatted code following Java conventions

## Tech Stack

- Java 17, Spring Boot 3
- Spring Web, Spring Data JPA, Validation
- H2 in-memory database
- JUnit 5, Spring Boot Test, MockMvc, AssertJ, Mockito

## API

### Get rewards for all customers

```

GET /api/rewards?start=YYYY-MM-DD\&end=YYYY-MM-DD

````

**Response:**
```json
{
  "start": "2024-01-01",
  "end": "2024-03-31",
  "customers": [
    {
      "customerId": 1,
      "customerName": "Alice",
      "monthlyPoints": [
        { "month": "2024-01", "points": 90 },
        { "month": "2024-02", "points": 57 },
        { "month": "2024-03", "points": 250 }
      ],
      "totalPoints": 397
    },
    ...
  ]
}
````

### Get rewards for a single customer

    GET /api/rewards/{customerId}?start=YYYY-MM-DD&end=YYYY-MM-DD

**Errors / Negative Scenarios:**

*   `400 Bad Request` if date format invalid or `end < start`
*   `404 Not Found` if customer does not exist
*   `400 Bad Request` for validation issues
*   `500 Internal Server Error` for unhandled cases

## Run Locally

```bash
# Build & test
mvn clean verify

# Run
mvn spring-boot:run

# Curl examples
curl "http://localhost:8080/api/rewards?start=2024-01-01&end=2024-03-31"
curl "http://localhost:8080/api/rewards/1?start=2024-01-01&end=2024-03-31"
```

H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:rewardsdb`)
