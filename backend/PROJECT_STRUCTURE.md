# Project Structure

Complete architecture documentation for Rule Engine.

## Directory Layout

```
rule-engine-vue/
├── src/                                # Backend source code
│   ├── main/
│   │   ├── java/com/ruleengine/
│   │   │   ├── RuleEngineApplication.java      # Spring Boot entry point
│   │   │   ├── controller/
│   │   │   │   └── RuleController.java         # REST API endpoints
│   │   │   ├── service/
│   │   │   │   └── RuleService.java            # Business logic
│   │   │   ├── repository/
│   │   │   │   └── RuleRepository.java         # Data access layer
│   │   │   ├── entity/
│   │   │   │   └── Rule.java                   # JPA entity
│   │   │   └── dto/
│   │   │       └── RuleDTO.java                # Data transfer objects
│   │   └── resources/
│   │       └── application.properties          # Spring configuration
│   └── test/                                    # Test files
│       └── java/com/ruleengine/
│           ├── service/RuleServiceTest.java
│           └── controller/RuleControllerTest.java
│
├── frontend/                           # Vue.js frontend
│   ├── src/
│   │   ├── components/
│   │   │   └── Navigation.vue          # Header navigation
│   │   ├── views/
│   │   │   ├── RuleList.vue            # List all rules
│   │   │   ├── RuleForm.vue            # Create/edit form
│   │   │   ├── RuleDetail.vue          # Detail view
│   │   │   └── RuleEvaluator.vue       # Test evaluations
│   │   ├── api/
│   │   │   └── ruleAPI.js              # API service
│   │   ├── router/
│   │   │   └── index.js                # Vue Router config
│   │   ├── App.vue                     # Root component
│   │   ├── main.js                     # Entry point
│   │   └── style.css                   # Global styles
│   ├── public/
│   │   └── index.html                  # HTML template
│   ├── index.html
│   ├── vite.config.js                  # Vite configuration
│   ├── tailwind.config.js              # Tailwind CSS config
│   ├── postcss.config.js               # PostCSS config
│   └── package.json                    # npm dependencies
│
├── pom.xml                             # Maven POM
├── docker-compose.yml                  # Docker Compose config
├── Dockerfile                          # Backend container
├── Dockerfile.frontend                 # Frontend container
├── nginx.conf                          # Nginx config
│
├── README.md                           # Main documentation
├── DEPLOYMENT.md                       # Deployment guide
├── CONTRIBUTING.md                     # Contributing guidelines
├── API_EXAMPLES.md                     # API examples
├── CHANGELOG.md                        # Version history
├── LICENSE                             # MIT License
├── .gitignore                          # Git ignore rules
├── quick-start.sh                      # Quick start script
└── .env.example                        # Environment template
```

## Architecture Overview

### Three-Tier Architecture

```
┌─────────────────────────────────────┐
│      Frontend Layer (Vue.js 3)       │
│  - Components                        │
│  - Views                             │
│  - Routing                           │
│  - HTTP Client                       │
└──────────────┬──────────────────────┘
               │ REST API
┌──────────────▼──────────────────────┐
│  API Layer (Spring Boot Controllers)│
│  - Request handling                 │
│  - Response formatting              │
│  - Exception handling               │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│  Business Layer (Spring Services)   │
│  - Business logic                   │
│  - Expression evaluation            │
│  - Data processing                  │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│  Data Layer (JPA/Hibernate)         │
│  - Entity mapping                   │
│  - Query execution                  │
│  - Transaction management           │
└──────────────┬──────────────────────┘
               │ JDBC
┌──────────────▼──────────────────────┐
│  Database (H2 / PostgreSQL)         │
│  - Data persistence                 │
│  - Indexes                          │
│  - Transactions                     │
└─────────────────────────────────────┘
```

## Data Flow

### Create Rule Flow
```
1. Vue Component (RuleForm.vue)
   ↓
2. API Service (ruleAPI.js)
   ↓
3. HTTP Request (POST /api/rules)
   ↓
4. Spring Controller (RuleController)
   ↓
5. Service Layer (RuleService)
   ↓
6. Repository (RuleRepository)
   ↓
7. Database (Rule Entity)
   ↓
8. Response → Frontend
```

### Evaluate Rule Flow
```
1. Vue Component (RuleEvaluator.vue)
   ↓
2. API Service (ruleAPI.js)
   ↓
3. HTTP Request (POST /api/rules/evaluate)
   ↓
4. Spring Controller (RuleController)
   ↓
5. Service Layer (RuleService)
   ↓
6. SpEL Parser (ExpressionParser)
   ↓
7. Evaluate Expression
   ↓
8. Update Execution Count
   ↓
9. Return Result → Frontend
```

## Technology Stack

### Backend
- **Framework**: Spring Boot 3.2
- **Language**: Java 17
- **ORM**: JPA/Hibernate
- **Database**: H2 (dev), PostgreSQL (prod)
- **Build Tool**: Maven 3.6+
- **Expression Language**: Spring Expression Language (SpEL)

### Frontend
- **Framework**: Vue.js 3.3
- **Build Tool**: Vite 4.4
- **Router**: Vue Router 4.2
- **HTTP Client**: Axios 1.6
- **Styling**: Tailwind CSS 3.3
- **Icons**: Lucide Vue
- **Package Manager**: npm 9+

### DevOps
- **Containerization**: Docker
- **Orchestration**: Docker Compose
- **Web Server**: Nginx
- **Database**: PostgreSQL 15 (production)

## Component Communication

### Backend Components
```
RuleController
    ↓
RuleService (interface)
    ↓
RuleServiceImpl
    ├─→ RuleRepository
    ├─→ ExpressionParser
    └─→ EntityNotFoundException
```

### Frontend Components
```
App.vue
  ├─→ Navigation.vue
  ├─→ Router
  │   ├─→ RuleList.vue
  │   ├─→ RuleForm.vue
  │   ├─→ RuleDetail.vue
  │   └─→ RuleEvaluator.vue
  └─→ ruleAPI.js (Axios)
```

## Database Schema

### Rules Table
```sql
CREATE TABLE rules (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  description VARCHAR(500),
  condition LONGTEXT NOT NULL,
  action LONGTEXT NOT NULL,
  priority INTEGER NOT NULL,
  status ENUM('ACTIVE', 'INACTIVE', 'ARCHIVED'),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  execution_count BIGINT DEFAULT 0,
  INDEX idx_status (status),
  INDEX idx_priority (priority),
  INDEX idx_created_at (created_at)
);
```

## API Endpoints

```
GET    /api/rules                    # Get all
POST   /api/rules                    # Create
GET    /api/rules/{id}               # Get by ID
PUT    /api/rules/{id}               # Update
DELETE /api/rules/{id}               # Delete
PATCH  /api/rules/{id}/toggle        # Toggle status
GET    /api/rules/active             # Active rules
GET    /api/rules/status/{status}    # By status
GET    /api/rules/search             # Search
POST   /api/rules/evaluate           # Evaluate
POST   /api/rules/evaluate-all       # Evaluate all
GET    /api/rules/health             # Health
```

## Configuration

### Spring Boot (application.properties)
- Database configuration
- JPA settings
- Logging level
- Server port
- CORS settings

### Vue.js (vite.config.js)
- Build output
- Dev server
- Plugin configuration

### Tailwind (tailwind.config.js)
- Content paths
- Theme customization
- Plugin configuration

## Dependencies

### Backend (pom.xml)
- spring-boot-starter-web
- spring-boot-starter-data-jpa
- spring-boot-starter-validation
- h2 (development)
- postgresql (production)
- lombok (development helper)
- junit-jupiter (testing)
- mockito (testing)

### Frontend (package.json)
- vue (core framework)
- vue-router (routing)
- axios (HTTP client)
- tailwindcss (styling)
- lucide-vue-next (icons)
- vite (build tool)

## Deployment Architecture

```
                 Users
                  ↓
        ┌─────────────────┐
        │   Nginx/CDN     │
        │  Static Files   │
        └────────┬────────┘
                  ↓
        ┌─────────────────┐
        │  Vue.js App     │
        │  (Frontend)     │
        └────────┬────────┘
                  ↓ REST API
        ┌─────────────────┐
        │  Spring Boot    │
        │  (Backend)      │
        └────────┬────────┘
                  ↓ JDBC
        ┌─────────────────┐
        │  PostgreSQL     │
        │  (Database)     │
        └─────────────────┘
```

## Performance Considerations

1. **Caching**: Query results cached by database
2. **Indexing**: Indexes on frequently queried columns
3. **Pagination**: Implement for large rule lists (future)
4. **Compression**: Gzip enabled for responses
5. **CDN**: Static assets can be served via CDN

## Security Considerations

1. **Input Validation**: All inputs validated
2. **CORS**: Properly configured
3. **Error Handling**: No sensitive data in errors
4. **SQL Injection**: Prevented by using JPA
5. **Expression Injection**: Limited SpEL context

## Monitoring & Logging

- Application logs via SLF4J
- Spring Boot Actuator endpoints
- Database query logging
- Performance metrics
- Error tracking

## Development Tools

- IDE: IntelliJ IDEA / VS Code
- Version Control: Git
- CI/CD: GitHub Actions
- Package Manager: Maven / npm
- Container: Docker / Docker Compose

## Code Quality

- Unit tests (JUnit 5, Mockito)
- Integration tests
- Code style guidelines
- Documentation
- Comments for complex logic
