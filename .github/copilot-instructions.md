# Travel Planning Website - Copilot Instructions

This workspace contains a Spring Boot application for travel planning with the following features:

## Project Features
- Route calculation and distance estimation
- Fuel cost estimation based on consumption and price
- Trip stops planning and management
- Travel checklist management
- Travel diary/log with expenses tracking

## Tech Stack
- **Backend**: Spring Boot, Java
- **Database**: PostgreSQL
- **Frontend**: Thymeleaf templates, HTML, CSS, JavaScript
- **Maps**: Leaflet.js for interactive maps
- **Build**: Maven

## Project Structure
- `src/main/java/com/travel/` - Java source code
  - `entity/` - JPA entities (Viagem, Parada, Abastecimento, etc.)
  - `repository/` - Spring Data JPA repositories
  - `service/` - Business logic services
  - `controller/` - REST API controllers and web controllers
- `src/main/resources/`
  - `templates/` - Thymeleaf HTML templates
  - `static/` - CSS, JS, images
  - `application.properties` - Spring Boot configuration

## Development Guidelines
- Use Portuguese naming for entities and fields (matches business domain)
- Follow Spring Boot best practices
- Use JPA for database operations
- Create RESTful APIs for data operations
- Use Thymeleaf for server-side rendering
- Include proper error handling and validation