# Bi-Ba-Tips

A repository containing a tips management system and a TIPS reachability microservice.

## TIPS Reachability Microservice

A Spring Boot microservice for checking if a beneficiary bank is reachable via the ECB TIPS (TARGET Instant Payment Settlement) network.

### Features

- **IBAN Parsing**: Extracts country code and bank identifier from IBANs using country-specific rules
- **BIC Lookup**: Maps bank identifiers to BICs using a PostgreSQL database
- **TIPS Directory Check**: Validates if the bank is reachable via TIPS network
- **Caffeine Caching**: 15-minute TTL cache for BIC lookups and TIPS reachability
- **Scheduled Sync**: Placeholder job for syncing TIPS directory data

### Technology Stack

- Java 21
- Spring Boot 3.2
- PostgreSQL 16
- Caffeine Cache
- Docker & Docker Compose

### Quick Start

```bash
# Start with Docker Compose
docker-compose up -d

# The API will be available at http://localhost:8080
```

### API Usage

**Check TIPS Reachability**

```bash
curl -X POST http://localhost:8080/api/v1/reachability \
  -H "Content-Type: application/json" \
  -d '{"iban": "DE89370400440532013000"}'
```

**Response**

```json
{
  "iban": "DE89370400440532013000",
  "bic": "COBADEFFXXX",
  "tipsReachable": true,
  "participantType": "DIRECT",
  "checkedAt": "2024-01-15T10:30:00Z"
}
```

### Project Structure

```
src/main/java/com/example/tipsreachability/
├── TipsReachabilityApplication.java   # Main application
├── config/
│   └── CacheConfig.java               # Caffeine cache configuration
├── controller/
│   ├── ReachabilityController.java    # REST API endpoint
│   └── GlobalExceptionHandler.java    # Error handling
├── dto/
│   ├── ReachabilityRequest.java       # Request DTO
│   └── ReachabilityResponse.java      # Response DTO
├── entity/
│   ├── BankDirectory.java             # Bank code to BIC mapping
│   └── TipsDirectory.java             # TIPS participant data
├── repository/
│   ├── BankDirectoryRepository.java   # Bank directory queries
│   └── TipsDirectoryRepository.java   # TIPS directory queries
├── scheduler/
│   └── TipsDirectorySyncJob.java      # Scheduled sync job
└── service/
    ├── BicLookupService.java          # BIC lookup with caching
    ├── IbanParserService.java         # IBAN parsing logic
    └── TipsReachabilityService.java   # Main reachability service
```

### Database Schema

**bank_directory**
| Column    | Type        | Description                    |
|-----------|-------------|--------------------------------|
| id        | BIGSERIAL   | Primary key                    |
| country   | VARCHAR(2)  | ISO country code               |
| bank_code | VARCHAR(20) | Bank identifier from IBAN      |
| bic       | VARCHAR(11) | Bank Identifier Code           |
| bank_name | VARCHAR     | Bank name                      |

**tips_directory**
| Column           | Type        | Description                    |
|------------------|-------------|--------------------------------|
| id               | BIGSERIAL   | Primary key                    |
| bic              | VARCHAR(11) | Bank Identifier Code (unique)  |
| participant_type | VARCHAR(50) | DIRECT or INDIRECT             |
| reachable        | BOOLEAN     | TIPS reachability status       |
| valid_from       | DATE        | Validity start date            |
| valid_to         | DATE        | Validity end date              |
| participant_name | VARCHAR     | Participant name               |

### Supported Countries

The IBAN parser supports the following country-specific bank code extraction rules:

| Country | Bank Code Position | Length |
|---------|-------------------|--------|
| DE      | 5-12              | 8      |
| NL      | 5-8               | 4      |
| FR      | 5-9               | 5      |
| ES      | 5-8               | 4      |
| IT      | 6-10              | 5      |
| BE      | 5-7               | 3      |
| AT      | 5-9               | 5      |
| And more...                       |

### Configuration

Environment variables:

| Variable    | Default     | Description          |
|-------------|-------------|----------------------|
| DB_HOST     | localhost   | PostgreSQL host      |
| DB_PORT     | 5432        | PostgreSQL port      |
| DB_NAME     | tipsdb      | Database name        |
| DB_USERNAME | tips        | Database username    |
| DB_PASSWORD | tips123     | Database password    |
| SERVER_PORT | 8080        | Application port     |

### Development

```bash
# Build without Docker
./mvnw clean package

# Run locally (requires PostgreSQL)
./mvnw spring-boot:run

# Run tests
./mvnw test
```

---

## Tips Management System (Python)

A simple and practical tips management system for storing, organizing, and retrieving useful tips and advice.

### Features

- Store tips with categories and tags
- Search and filter tips by keyword, category, or tag
- Display tips in a formatted, easy-to-read manner
- Command-line interface for quick access

### Usage

```bash
# Add a tip
python tips.py add "Remember to commit often" --category git --tags version-control,best-practice

# List all tips
python tips.py list

# Search for tips
python tips.py search git

# Filter by category
python tips.py filter --category programming

# Filter by tag
python tips.py filter --tag productivity
```

### Data Storage

Tips are stored in a JSON file (`tips_data.json`) for easy portability and version control.

## License

MIT
