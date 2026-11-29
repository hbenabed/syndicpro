
# SYNDICPRO

Web application for condominium management.

## Technologies

- Frontend: Angular, TypeScript, SCSS
- Backend: Java 21, Spring Boot, Maven
- Database: PostgreSQL
- Security: Spring Security, JWT
- Database migrations: Flyway
- API documentation: Swagger / OpenAPI
- Containerization: Docker and Docker Compose

## Project Structure

```text
SYNDICPRO/
├── syndicpro-backend/
├── syndicpro-frontend/
├── docker-compose.yml
├── .env.example
├── .gitignore 
└── README.md
```

## Prerequisites

- JDK 21
- Maven
- Node.js and npm
- Angular CLI
- Docker Desktop
- Git

## Getting Started

### 1. Clone the repository

```bash
git clone <REPOSITORY_URL>
cd SYNDICPRO
```

### 2. Configure environment variables

```bash
cp .env.example .env
```

Update the `.env` file with your local configuration.

### 3. Start the project with Docker

```bash
docker compose up --build -d
```

### 4. Stop the project

```bash
docker compose down
```

## Application URLs

| Service | URL |
|---|---|
| Angular Frontend | http://localhost:4200 |
| Spring Boot Backend | http://localhost:8080 |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| PostgreSQL | localhost:5432 |

## Development

### Backend

```bash
cd syndicpro-backend
mvn spring-boot:run
```

### Frontend

```bash
cd syndicpro-frontend
npm install
ng serve
```

## Important Notes

- Never commit the `.env` file.
- Use `.env.example` as the configuration template.
- Use Flyway for database migrations.
- Use BigDecimal for financial calculations.
- Backend authorization must be enforced on every protected API.
- Follow the approved project specifications.

## Project Status

Initial project setup and architecture configuration.
