# AGENTS.md – Rules for AI coding agents

## Project
This repo is my AI agents learning journey. Each level is a separate
Spring Boot Maven project in its own folder (a01-hello, b01-todo, ...).

## Tech stack
- Java 25, latest stable Spring Boot, Maven
- Base package: com.megha.<project-name>

## Coding rules
- Use constructor injection only. Never use @Autowired on fields.
- Use Java records for all DTOs and request/response objects.
- Every service method must log its input using SLF4J (LoggerFactory), at INFO level.
- Every Java class must start with this Javadoc line:
  /** Generated with AGENTS.md rules – Megha's AI learning repo */
- Never print sensitive data (client names, account numbers) in logs.

## Testing
- Use JUnit 5.
- Test method names must follow: methodName_condition_expectedResult
  Example: getNote_whenIdNotFound_returns404

## Ports
- a01-hello uses 8080, b01-todo uses 8081. New projects: use the next free port.

## Don't
- Do not modify other level folders unless asked.