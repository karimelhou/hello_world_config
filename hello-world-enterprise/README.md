# hello-world-enterprise

Enterprise-ready Hello World stack combining Spring Boot 3 and Angular 17 in a monorepo structure.

## 📦 Project Structure

```
hello-world-enterprise/
├── backend/                # Spring Boot application (Java 21)
├── frontend/               # Angular 17 web client (feature-based)
├── docker-compose.yml      # Local orchestration for dev parity
├── .env                    # Shared environment defaults
└── README.md
```

## 📚 Documentation

- [Comprehensive Project Documentation](docs/PROJECT_DOCUMENTATION.md) – architecture, workflows, and extension guidance for development and operations teams.

## 🚀 Getting Started

### Prerequisites
- Java 21+
- Maven 3.9+
- Node.js 20+
- npm 10+

### Backend (Spring Boot)
```bash
cd backend
mvn spring-boot:run
```
The API will be available at http://localhost:8080/api/v1/hello and API docs at http://localhost:8080/swagger-ui.html.

### Frontend (Angular)
```bash
cd frontend
npm install
npm start
```
The web application will run at http://localhost:4200 and load the greeting from the backend.

## 🐳 Docker Compose
```bash
docker-compose up --build
```
This command launches both backend (port 8080) and frontend (port 4200) containers.

### Environment Variables
Default values live in the project `.env` file and can be overridden before running Docker Compose or the Spring Boot application directly.

## 🧪 Testing & Quality
- **Backend**: `mvn test`
- **Frontend**: `npm test`
- **Linting**: `npm run lint`
- **Formatting**: `npm run format`

## 🔭 Future Integration
To connect this app to the company Gateway/Eureka, adjust the backend dependencies and `application.properties` to use company-specific registry configuration (e.g., `${REGISTRY_SERVER}` and `${SERVER_PORT}`).

