# Interview Question Generator

Generates interview questions on a given topic using Ollama.

## Prerequisites

- Java 17
- [Ollama](https://ollama.ai) installed and running

## Setup

1. Start Ollama and pull a model:
   ```bash
   ollama pull smollm:135m
   ```

2. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

## Usage

**GET** `/interview-qs?topic=Java&difficulty=medium`

- `topic` – Subject for questions (e.g. Java, Spring Boot)
- `difficulty` – `easy`, `medium`, or `hard`

## Example

```
GET http://localhost:1212/interview-qs?topic=Java&difficulty=easy
```
