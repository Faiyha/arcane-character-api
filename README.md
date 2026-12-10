
# Arcane Character REST API

## Project Description
This project is a RESTful API developed using Java and Spring Boot for CSC 340 Assignment 3. It allows users to manage characters from the Arcane universe.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL (Neon)
- Maven
- Docker
- Render
- GitHub

## Features
- Create new characters
- Retrieve all characters
- Retrieve a character by ID
- Update existing characters
- Delete characters
- Search and filter characters
- Input validation and error handling
- PostgreSQL database integration

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/characters` | Retrieve all characters |
| GET | `/api/characters/{id}` | Retrieve a character by ID |
| POST | `/api/characters` | Create a new character |
| PUT | `/api/characters/{id}` | Update a character |
| DELETE | `/api/characters/{id}` | Delete a character |
| GET | `/api/characters?name=Jinx` | Search characters by name |

## Example Character

```json
{
  "characterId": 1,
  "name": "Jinx",
  "description": "A brilliant but chaotic inventor from Zaun.",
  "role": "Inventor",
  "universe": "Arcane"
}
```

## Live Deployment

The application is deployed on Render and uses Neon PostgreSQL for database storage.

**Live API:** https://arcane-character-api.onrender.com/api/characters

## Running Locally

1. Clone the GitHub repository.
2. Configure the PostgreSQL database connection using environment variables.
3. Run the application using Maven.
4. Access the API at `http://localhost:8080/api/characters`.

## Author

Faiyha Dafalla

CSC 340 — Software Engineering
