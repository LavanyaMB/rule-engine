# Rule Engine - Vue.js & Spring Boot

A complete, production-ready Rule Engine application with Java Spring Boot backend and Vue.js 3 frontend.

## ✨ Features

- **Rule Management**: CRUD operations for rules
- **Rule Evaluation**: SpEL expression evaluation
- **REST API**: 11+ API endpoints
- **Vue.js 3**: Modern, reactive frontend
- **Database**: H2 (dev) and PostgreSQL (prod)
- **Docker**: Full containerization support
- **Tests**: Unit and integration tests

## 🛠️ Tech Stack

- **Backend**: Java 17, Spring Boot 3.2, JPA/Hibernate
- **Frontend**: Vue 3, Vite, Tailwind CSS, Axios
- **Database**: H2, PostgreSQL
- **DevOps**: Docker, Docker Compose

## 📋 Requirements

- Java 17+
- Maven 3.6+
- Node.js 18+
- npm 9+

## 🚀 Quick Start

### Backend
```bash
mvn clean install -DskipTests
mvn spring-boot:run
```
Backend: http://localhost:8080/api

### Frontend
```bash
cd frontend
npm install
npm run dev
```
Frontend: http://localhost:5173

## 📚 Project Structure

```
rule-engine-vue/
├── src/main/java/com/ruleengine/     # Backend Java
├── frontend/src/                      # Frontend Vue.js
├── pom.xml                            # Maven
├── frontend/package.json              # npm
├── docker-compose.yml                 # Docker
└── README.md                          # Docs
```

## 📖 API Endpoints

- `GET /api/rules` - Get all
- `POST /api/rules` - Create
- `GET /api/rules/{id}` - Get by ID
- `PUT /api/rules/{id}` - Update
- `DELETE /api/rules/{id}` - Delete
- `PATCH /api/rules/{id}/toggle` - Toggle status
- `POST /api/rules/evaluate` - Evaluate
- `POST /api/rules/evaluate-all` - Evaluate all
- `GET /api/rules/health` - Health check

## 🧪 Testing

```bash
mvn test
```

## 🐳 Docker

```bash
docker-compose up
```

## 📄 License

MIT License

## 🤝 Contributing

Contributions welcome!

---

**Happy Building!** 🚀
